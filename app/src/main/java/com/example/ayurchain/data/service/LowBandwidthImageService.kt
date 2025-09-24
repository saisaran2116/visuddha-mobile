package com.example.ayurchain.data.service

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream

class LowBandwidthImageService(private val context: Context) {
    
    companion object {
        private const val MAX_IMAGE_SIZE_KB = 50 // 50KB for rural/low-bandwidth
        private const val COMPRESSION_QUALITY = 60 // 60% quality for smaller size
        private const val THUMBNAIL_SIZE = 200 // 200px thumbnail
    }
    
    /**
     * Compress image for low-bandwidth environments
     */
    suspend fun compressImageForRural(
        imageUri: Uri,
        maxSizeKB: Int = MAX_IMAGE_SIZE_KB
    ): Result<ByteArray> = withContext(Dispatchers.IO) {
        try {
            val inputStream = context.contentResolver.openInputStream(imageUri)
            val originalBitmap = BitmapFactory.decodeStream(inputStream)
            inputStream?.close()
            
            if (originalBitmap == null) {
                return@withContext Result.failure(Exception("Failed to decode image"))
            }
            
            // Calculate compression ratio
            val compressionRatio = calculateCompressionRatio(originalBitmap, maxSizeKB)
            
            // Create compressed bitmap
            val compressedBitmap = Bitmap.createScaledBitmap(
                originalBitmap,
                (originalBitmap.width * compressionRatio).toInt(),
                (originalBitmap.height * compressionRatio).toInt(),
                true
            )
            
            // Compress to byte array
            val outputStream = ByteArrayOutputStream()
            compressedBitmap.compress(
                Bitmap.CompressFormat.JPEG,
                COMPRESSION_QUALITY,
                outputStream
            )
            
            val compressedBytes = outputStream.toByteArray()
            outputStream.close()
            
            // Clean up
            originalBitmap.recycle()
            compressedBitmap.recycle()
            
            Result.success(compressedBytes)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Create thumbnail for quick loading
     */
    suspend fun createThumbnail(
        imageUri: Uri,
        size: Int = THUMBNAIL_SIZE
    ): Result<Bitmap> = withContext(Dispatchers.IO) {
        try {
            val inputStream = context.contentResolver.openInputStream(imageUri)
            val originalBitmap = BitmapFactory.decodeStream(inputStream)
            inputStream?.close()
            
            if (originalBitmap == null) {
                return@withContext Result.failure(Exception("Failed to decode image"))
            }
            
            // Calculate thumbnail dimensions maintaining aspect ratio
            val aspectRatio = originalBitmap.width.toFloat() / originalBitmap.height.toFloat()
            val thumbnailWidth: Int
            val thumbnailHeight: Int
            
            if (aspectRatio > 1) {
                // Landscape
                thumbnailWidth = size
                thumbnailHeight = (size / aspectRatio).toInt()
            } else {
                // Portrait or square
                thumbnailHeight = size
                thumbnailWidth = (size * aspectRatio).toInt()
            }
            
            val thumbnail = Bitmap.createScaledBitmap(
                originalBitmap,
                thumbnailWidth,
                thumbnailHeight,
                true
            )
            
            originalBitmap.recycle()
            Result.success(thumbnail)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Save compressed image to local storage
     */
    suspend fun saveCompressedImage(
        imageBytes: ByteArray,
        fileName: String
    ): Result<String> = withContext(Dispatchers.IO) {
        try {
            val imagesDir = File(context.filesDir, "compressed_images")
            if (!imagesDir.exists()) {
                imagesDir.mkdirs()
            }
            
            val imageFile = File(imagesDir, fileName)
            val outputStream = FileOutputStream(imageFile)
            outputStream.write(imageBytes)
            outputStream.close()
            
            Result.success(imageFile.absolutePath)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Load image with progressive loading for low bandwidth
     */
    suspend fun loadImageProgressively(
        imagePath: String,
        onProgress: (Int) -> Unit
    ): Result<Bitmap> = withContext(Dispatchers.IO) {
        try {
            // Simulate progressive loading
            onProgress(25)
            kotlinx.coroutines.delay(100)
            
            onProgress(50)
            val bitmap = BitmapFactory.decodeFile(imagePath)
            
            onProgress(75)
            kotlinx.coroutines.delay(100)
            
            onProgress(100)
            
            if (bitmap == null) {
                Result.failure(Exception("Failed to load image"))
            } else {
                Result.success(bitmap)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Calculate compression ratio based on target size
     */
    private fun calculateCompressionRatio(bitmap: Bitmap, maxSizeKB: Int): Float {
        val currentSizeKB = (bitmap.width * bitmap.height * 4) / 1024 // Rough estimate
        return if (currentSizeKB <= maxSizeKB) {
            1.0f // No compression needed
        } else {
            kotlin.math.sqrt(maxSizeKB.toFloat() / currentSizeKB.toFloat())
        }
    }
    
    /**
     * Get image size in KB
     */
    fun getImageSizeKB(imageBytes: ByteArray): Int {
        return imageBytes.size / 1024
    }
    
    /**
     * Check if image needs compression for rural environment
     */
    fun needsCompression(imageBytes: ByteArray): Boolean {
        return getImageSizeKB(imageBytes) > MAX_IMAGE_SIZE_KB
    }
    
    /**
     * Create multiple quality versions for different network conditions
     */
    suspend fun createAdaptiveImageVersions(imageUri: Uri): Result<AdaptiveImageVersions> = withContext(Dispatchers.IO) {
        try {
            // High quality for good connections
            val highQuality = compressImageForRural(imageUri, 200) // 200KB
            
            // Medium quality for moderate connections
            val mediumQuality = compressImageForRural(imageUri, 100) // 100KB
            
            // Low quality for poor connections
            val lowQuality = compressImageForRural(imageUri, 50) // 50KB
            
            // Thumbnail for very poor connections
            val thumbnail = createThumbnail(imageUri, 100) // 100px thumbnail
            
            if (highQuality.isSuccess && mediumQuality.isSuccess && 
                lowQuality.isSuccess && thumbnail.isSuccess) {
                Result.success(
                    AdaptiveImageVersions(
                        highQuality = highQuality.getOrThrow(),
                        mediumQuality = mediumQuality.getOrThrow(),
                        lowQuality = lowQuality.getOrThrow(),
                        thumbnail = thumbnail.getOrThrow()
                    )
                )
            } else {
                Result.failure(Exception("Failed to create adaptive image versions"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

data class AdaptiveImageVersions(
    val highQuality: ByteArray,
    val mediumQuality: ByteArray,
    val lowQuality: ByteArray,
    val thumbnail: Bitmap
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as AdaptiveImageVersions

        if (!highQuality.contentEquals(other.highQuality)) return false
        if (!mediumQuality.contentEquals(other.mediumQuality)) return false
        if (!lowQuality.contentEquals(other.lowQuality)) return false
        if (thumbnail != other.thumbnail) return false

        return true
    }

    override fun hashCode(): Int {
        var result = highQuality.contentHashCode()
        result = 31 * result + mediumQuality.contentHashCode()
        result = 31 * result + lowQuality.contentHashCode()
        result = 31 * result + thumbnail.hashCode()
        return result
    }
}
