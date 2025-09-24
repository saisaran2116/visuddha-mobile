package com.example.ayurchain.data.service

import android.content.Context
import android.net.Uri
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import com.example.ayurchain.utils.PermissionUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.io.File
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class CameraService(
    private val context: Context,
    private val lifecycleOwner: LifecycleOwner
) {
    private var imageCapture: ImageCapture? = null
    private var camera: Camera? = null
    private var cameraProvider: ProcessCameraProvider? = null
    private var previewView: PreviewView? = null
    private lateinit var cameraExecutor: ExecutorService

    private val _capturedImages = MutableStateFlow<List<Uri>>(emptyList())
    val capturedImages: StateFlow<List<Uri>> = _capturedImages.asStateFlow()

    private val _isCapturing = MutableStateFlow(false)
    val isCapturing: StateFlow<Boolean> = _isCapturing.asStateFlow()

    private val _permissionGranted = MutableStateFlow(false)
    val permissionGranted: StateFlow<Boolean> = _permissionGranted.asStateFlow()

    fun checkCameraPermission(): Boolean {
        val hasPermission = PermissionUtils.isCameraPermissionGranted(context)
        _permissionGranted.value = hasPermission
        return hasPermission
    }

    fun initializeCamera(previewView: PreviewView) {
        if (!checkCameraPermission()) {
            android.util.Log.e("CameraService", "Camera permission not granted")
            return
        }
        
        this.previewView = previewView
        cameraExecutor = Executors.newSingleThreadExecutor()
        
        val cameraProviderFuture = ProcessCameraProvider.getInstance(context)
        cameraProviderFuture.addListener({
            try {
                cameraProvider = cameraProviderFuture.get()
                bindCameraUseCases(previewView)
            } catch (e: Exception) {
                android.util.Log.e("CameraService", "Failed to initialize camera: ${e.message}")
            }
        }, ContextCompat.getMainExecutor(context))
    }

    private fun bindCameraUseCases(previewView: PreviewView) {
        val cameraProvider = cameraProvider ?: return

        // Preview
        val preview = Preview.Builder()
            .build()
            .also {
                it.setSurfaceProvider(previewView.surfaceProvider)
            }

        // ImageCapture
        imageCapture = ImageCapture.Builder()
            .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
            .build()

        // Select back camera as a default
        val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA

        try {
            // Unbind use cases before rebinding
            cameraProvider.unbindAll()

            // Bind use cases to camera
            camera = cameraProvider.bindToLifecycle(
                lifecycleOwner,
                cameraSelector,
                preview,
                imageCapture
            )

        } catch (exc: Exception) {
            // Handle camera binding error
        }
    }

    fun captureImage(onImageCaptured: (Uri) -> Unit, onError: (Exception) -> Unit) {
        val imageCapture = imageCapture ?: return

        _isCapturing.value = true

        // Create output file to hold the image
        val photoFile = File(
            context.getExternalFilesDir(null),
            SimpleDateFormat("yyyy-MM-dd-HH-mm-ss-SSS", Locale.US)
                .format(System.currentTimeMillis()) + ".jpg"
        )

        // Create output options object which contains file + metadata
        val outputOptions = ImageCapture.OutputFileOptions.Builder(photoFile).build()

        // Set up image capture listener, which is triggered after photo has
        // been taken
        imageCapture.takePicture(
            outputOptions,
            ContextCompat.getMainExecutor(context),
            object : ImageCapture.OnImageSavedCallback {
                override fun onError(exception: ImageCaptureException) {
                    _isCapturing.value = false
                    onError(exception)
                }

                override fun onImageSaved(output: ImageCapture.OutputFileResults) {
                    val savedUri = Uri.fromFile(photoFile)
                    val currentImages = _capturedImages.value.toMutableList()
                    currentImages.add(savedUri)
                    _capturedImages.value = currentImages
                    _isCapturing.value = false
                    onImageCaptured(savedUri)
                }
            }
        )
    }

    fun removeImage(uri: Uri) {
        val currentImages = _capturedImages.value.toMutableList()
        currentImages.remove(uri)
        _capturedImages.value = currentImages
        
        // Delete the file
        try {
            File(uri.path ?: "").delete()
        } catch (e: Exception) {
            // Handle file deletion error
        }
    }

    fun clearAllImages() {
        _capturedImages.value.forEach { uri ->
            try {
                File(uri.path ?: "").delete()
            } catch (e: Exception) {
                // Handle file deletion error
            }
        }
        _capturedImages.value = emptyList()
    }

    fun switchCamera() {
        val cameraProvider = cameraProvider ?: return
        val currentCameraSelector = camera?.cameraInfo?.cameraSelector
        
        val newCameraSelector = if (currentCameraSelector == CameraSelector.DEFAULT_BACK_CAMERA) {
            CameraSelector.DEFAULT_FRONT_CAMERA
        } else {
            CameraSelector.DEFAULT_BACK_CAMERA
        }
        
        // Rebind camera with new selector
        try {
            cameraProvider.unbindAll()
            previewView?.let { bindCameraUseCases(it) }
        } catch (exc: Exception) {
            // Handle camera switching error
        }
    }

    fun cleanup() {
        cameraExecutor.shutdown()
        cameraProvider?.unbindAll()
    }
}
