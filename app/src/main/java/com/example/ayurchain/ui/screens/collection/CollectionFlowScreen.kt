package com.example.ayurchain.ui.screens.collection

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.camera.view.PreviewView
import coil.compose.AsyncImage
import com.example.ayurchain.R
import com.example.ayurchain.data.model.HerbSpecies
import com.example.ayurchain.data.model.QualityGrade
import com.example.ayurchain.data.service.CameraService
import com.example.ayurchain.data.service.LocationService
import com.example.ayurchain.navigation.Screen
import com.example.ayurchain.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CollectionFlowScreen(
    navController: androidx.navigation.NavController
) {
    var currentStep by remember { mutableStateOf(1) }
    var selectedSpecies by remember { mutableStateOf<HerbSpecies?>(null) }
    var location by remember { mutableStateOf<Pair<Double, Double>?>(null) }
    var capturedImages by remember { mutableStateOf<List<android.net.Uri>>(emptyList()) }
    var moisturePercentage by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var qualityGrade by remember { mutableStateOf<QualityGrade>(QualityGrade.GOOD) }
    var isLoading by remember { mutableStateOf(false) }
    var showCamera by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val lifecycleOwner = androidx.lifecycle.compose.LocalLifecycleOwner.current
    val cameraService = remember { CameraService(context, lifecycleOwner) }
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "New Collection",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AyurGreen
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(AyurBeige)
                .padding(paddingValues)
        ) {
            // Progress indicator
            LinearProgressIndicator(
                progress = currentStep / 5f,
                modifier = Modifier.fillMaxWidth(),
                color = AyurGreen,
                trackColor = AyurLightGrey
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Step $currentStep of 5",
                fontSize = 14.sp,
                color = AyurCharcoal,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Step content
            when (currentStep) {
                1 -> SpeciesSelectionStep(
                    selectedSpecies = selectedSpecies,
                    onSpeciesSelected = { selectedSpecies = it },
                    onNext = { if (selectedSpecies != null) currentStep = 2 }
                )
                2 -> LocationCaptureStep(
                    location = location,
                    onLocationCaptured = { location = it },
                    onNext = { if (location != null) currentStep = 3 },
                    onBack = { currentStep = 1 }
                )
                3 -> PhotoCaptureStep(
                    capturedImages = capturedImages,
                    onImagesCaptured = { capturedImages = it },
                    onNext = { if (capturedImages.isNotEmpty()) currentStep = 4 },
                    onBack = { currentStep = 2 },
                    cameraService = cameraService,
                    showCamera = showCamera,
                    onShowCamera = { showCamera = it }
                )
                4 -> QualityMetricsStep(
                    moisturePercentage = moisturePercentage,
                    notes = notes,
                    qualityGrade = qualityGrade,
                    onMoistureChanged = { moisturePercentage = it },
                    onNotesChanged = { notes = it },
                    onQualityGradeChanged = { qualityGrade = it },
                    onNext = { currentStep = 5 },
                    onBack = { currentStep = 3 }
                )
                5 -> ReviewSubmitStep(
                    species = selectedSpecies,
                    location = location,
                    images = capturedImages,
                    moisturePercentage = moisturePercentage,
                    notes = notes,
                    qualityGrade = qualityGrade,
                    isLoading = isLoading,
                    onSubmit = {
                        isLoading = true
                        // TODO: Save collection and sync
                        navController.navigate(Screen.Dashboard.route)
                    },
                    onBack = { currentStep = 4 }
                )
            }
        }
    }
}

@Composable
fun SpeciesSelectionStep(
    selectedSpecies: HerbSpecies?,
    onSpeciesSelected: (HerbSpecies) -> Unit,
    onNext: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    
    val mockSpecies = listOf(
        HerbSpecies("1", "Ashwagandha", "Withania somnifera", "Adaptogenic herb", "Adaptogenic"),
        HerbSpecies("2", "Tulsi", "Ocimum sanctum", "Sacred basil", "Sacred"),
        HerbSpecies("3", "Neem", "Azadirachta indica", "Medicinal tree", "Medicinal"),
        HerbSpecies("4", "Amla", "Phyllanthus emblica", "Indian gooseberry", "Fruit"),
        HerbSpecies("5", "Giloy", "Tinospora cordifolia", "Heart-leaved moonseed", "Climber")
    )
    
    val filteredSpecies = mockSpecies.filter { 
        it.name.contains(searchQuery, ignoreCase = true) || 
        it.scientificName.contains(searchQuery, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = White),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "🌿 Select Herb Species",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = AyurGreen
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Choose the herb species you're collecting",
                    fontSize = 16.sp,
                    color = AyurCharcoal
                )
            }
        }

        // Search field
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Search species...") },
            leadingIcon = {
                Icon(Icons.Default.Search, contentDescription = "Search")
            },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = AyurGreen,
                focusedLabelColor = AyurGreen,
                cursorColor = AyurGreen
            ),
            shape = RoundedCornerShape(12.dp)
        )

        // Species list
        filteredSpecies.forEach { species ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (selectedSpecies?.id == species.id) 
                        AyurGreen.copy(alpha = 0.1f) else White
                ),
                shape = RoundedCornerShape(12.dp),
                onClick = { onSpeciesSelected(species) }
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = species.name,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = AyurGreen
                    )
                    Text(
                        text = species.scientificName,
                        fontSize = 14.sp,
                        color = AyurCharcoal.copy(alpha = 0.7f),
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                    )
                    Text(
                        text = species.description ?: "",
                        fontSize = 14.sp,
                        color = AyurCharcoal
                    )
                }
            }
        }

        // Next button
        Button(
            onClick = onNext,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = AyurGreen),
            shape = RoundedCornerShape(12.dp),
            enabled = selectedSpecies != null
        ) {
            Text(
                text = "Next: Capture Location",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun LocationCaptureStep(
    location: Pair<Double, Double>?,
    onLocationCaptured: (Pair<Double, Double>) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    var isCapturingLocation by remember { mutableStateOf(false) }
    var locationName by remember { mutableStateOf("") }
    var showMap by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = White),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "📍 Capture Location",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = AyurGreen
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Get your current GPS location for accurate tracking",
                    fontSize = 16.sp,
                    color = AyurCharcoal
                )
            }
        }

        // Location capture button
        Button(
            onClick = {
                isCapturingLocation = true
                // TODO: Implement actual location capture
                // Simulate location capture
                onLocationCaptured(28.6139 to 77.2090) // Delhi coordinates as example
                locationName = "Delhi, India"
                isCapturingLocation = false
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = AyurOrange),
            shape = RoundedCornerShape(12.dp),
            enabled = !isCapturingLocation
        ) {
            if (isCapturingLocation) {
                CircularProgressIndicator(
                    color = Color.White,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Capturing Location...")
            } else {
                Icon(Icons.Default.MyLocation, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Capture Current Location")
            }
        }

        // Location display
        if (location != null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = StatusGreen.copy(alpha = 0.1f)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "✅ Location Captured",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = StatusGreen
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Latitude: ${location.first}",
                        fontSize = 14.sp,
                        color = AyurCharcoal
                    )
                    Text(
                        text = "Longitude: ${location.second}",
                        fontSize = 14.sp,
                        color = AyurCharcoal
                    )
                    if (locationName.isNotEmpty()) {
                        Text(
                            text = "Location: $locationName",
                            fontSize = 14.sp,
                            color = AyurCharcoal
                        )
                    }
                }
            }

            // Map preview button
            Button(
                onClick = { showMap = true },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = AyurGreenLight),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Map, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("View on Map")
            }
        }

        // Navigation buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Back")
            }
            Button(
                onClick = onNext,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = AyurGreen),
                shape = RoundedCornerShape(12.dp),
                enabled = location != null
            ) {
                Text("Next: Take Photos")
            }
        }
    }
}

@Composable
fun PhotoCaptureStep(
    capturedImages: List<android.net.Uri>,
    onImagesCaptured: (List<android.net.Uri>) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
    cameraService: CameraService,
    showCamera: Boolean,
    onShowCamera: (Boolean) -> Unit
) {
    val context = LocalContext.current
    var hasCameraPermission by remember { mutableStateOf(false) }
    var showPermissionDialog by remember { mutableStateOf(false) }
    
    // Camera permission launcher
    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        hasCameraPermission = isGranted
        if (isGranted) {
            cameraService.checkCameraPermission()
        } else {
            showPermissionDialog = true
        }
    }
    
    // Check permission on first load
    LaunchedEffect(Unit) {
        hasCameraPermission = cameraService.checkCameraPermission()
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = White),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "📸 Capture Photos",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = AyurGreen
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Take clear photos of the herb collection (minimum 1 required)",
                    fontSize = 16.sp,
                    color = AyurCharcoal
                )
            }
        }

        // Start Camera Button
        if (!showCamera) {
            Button(
                onClick = { 
                    if (hasCameraPermission) {
                        onShowCamera(true)
                    } else {
                        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = AyurGreen),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.CameraAlt,
                    contentDescription = "Start Camera",
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (hasCameraPermission) "Start Camera" else "Grant Camera Permission",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Camera preview
        if (showCamera && hasCameraPermission) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Black),
                shape = RoundedCornerShape(12.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    AndroidView(
                        factory = { context ->
                            PreviewView(context).apply {
                                scaleType = PreviewView.ScaleType.FILL_CENTER
                                cameraService.initializeCamera(this)
                            }
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                    
                    // Loading indicator
                    if (capturedImages.isEmpty()) {
                        CircularProgressIndicator(
                            color = AyurGreen,
                            modifier = Modifier.size(48.dp)
                        )
                    }
                }
            }

            // Camera controls
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { onShowCamera(false) }
                ) {
                    Icon(
                        Icons.Default.Close,
                        contentDescription = "Close Camera",
                        tint = Color.White
                    )
                }
                
                FloatingActionButton(
                    onClick = {
                        cameraService.captureImage(
                            onImageCaptured = { uri ->
                                val newImages = capturedImages + uri
                                onImagesCaptured(newImages)
                            },
                            onError = { /* Handle error */ }
                        )
                    },
                    containerColor = Color.White,
                    contentColor = AyurGreen
                ) {
                    Icon(Icons.Default.CameraAlt, contentDescription = "Capture")
                }
                
                IconButton(
                    onClick = { cameraService.switchCamera() }
                ) {
                    Icon(
                        Icons.Default.FlipCameraAndroid,
                        contentDescription = "Switch Camera",
                        tint = Color.White
                    )
                }
            }
        } else {
            // Camera button
            Button(
                onClick = { 
                    if (hasCameraPermission) {
                        onShowCamera(true)
                    } else {
                        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = AyurOrange),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.CameraAlt, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (hasCameraPermission) "Open Camera" else "Grant Camera Permission")
            }
        }
        
        // Permission denied dialog
        if (showPermissionDialog) {
            AlertDialog(
                onDismissRequest = { showPermissionDialog = false },
                title = {
                    Text(
                        text = "Camera Permission Required",
                        fontWeight = FontWeight.Bold,
                        color = AyurCharcoal
                    )
                },
                text = {
                    Text(
                        text = "This app needs camera permission to capture photos of herbs. Please grant permission in settings.",
                        color = AyurCharcoal
                    )
                },
                confirmButton = {
                    Button(
                        onClick = { showPermissionDialog = false },
                        colors = ButtonDefaults.buttonColors(containerColor = AyurGreen)
                    ) {
                        Text("OK")
                    }
                }
            )
        }

        // Captured images gallery
        if (capturedImages.isNotEmpty()) {
            Text(
                text = "Captured Photos (${capturedImages.size})",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = AyurCharcoal
            )
            
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(capturedImages) { uri ->
                    Card(
                        modifier = Modifier
                            .size(100.dp),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Box {
                            AsyncImage(
                                model = uri,
                                contentDescription = "Captured Image",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = androidx.compose.ui.layout.ContentScale.Crop
                            )
                            IconButton(
                                onClick = {
                                    val newImages = capturedImages.filter { it != uri }
                                    onImagesCaptured(newImages)
                                },
                                modifier = Modifier.align(Alignment.TopEnd)
                            ) {
                                Icon(
                                    Icons.Default.Close,
                                    contentDescription = "Remove",
                                    tint = StatusRed
                                )
                            }
                        }
                    }
                }
            }
        }

        // Navigation buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Back")
            }
            Button(
                onClick = onNext,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = AyurGreen),
                shape = RoundedCornerShape(12.dp),
                enabled = capturedImages.isNotEmpty()
            ) {
                Text("Next: Quality Metrics")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QualityMetricsStep(
    moisturePercentage: String,
    notes: String,
    qualityGrade: QualityGrade,
    onMoistureChanged: (String) -> Unit,
    onNotesChanged: (String) -> Unit,
    onQualityGradeChanged: (QualityGrade) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = White),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "📊 Quality Metrics",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = AyurGreen
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Enter quality measurements and observations",
                    fontSize = 16.sp,
                    color = AyurCharcoal
                )
            }
        }

        // Moisture percentage
        OutlinedTextField(
            value = moisturePercentage,
            onValueChange = onMoistureChanged,
            label = { Text("Moisture Percentage") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = AyurGreen,
                focusedLabelColor = AyurGreen,
                cursorColor = AyurGreen
            ),
            shape = RoundedCornerShape(12.dp),
            suffix = { Text("%") }
        )

        // Quality grade dropdown
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = when (qualityGrade) {
                    QualityGrade.EXCELLENT -> "Excellent"
                    QualityGrade.GOOD -> "Good"
                    QualityGrade.FAIR -> "Fair"
                    QualityGrade.POOR -> "Poor"
                },
                onValueChange = {},
                readOnly = true,
                label = { Text("Quality Grade") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = AyurGreen,
                    focusedLabelColor = AyurGreen
                ),
                shape = RoundedCornerShape(12.dp)
            )
            
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                QualityGrade.values().forEach { grade ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                when (grade) {
                                    QualityGrade.EXCELLENT -> "Excellent"
                                    QualityGrade.GOOD -> "Good"
                                    QualityGrade.FAIR -> "Fair"
                                    QualityGrade.POOR -> "Poor"
                                }
                            )
                        },
                        onClick = {
                            onQualityGradeChanged(grade)
                            expanded = false
                        }
                    )
                }
            }
        }

        // Notes
        OutlinedTextField(
            value = notes,
            onValueChange = onNotesChanged,
            label = { Text("Notes & Observations") },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = AyurGreen,
                focusedLabelColor = AyurGreen,
                cursorColor = AyurGreen
            ),
            shape = RoundedCornerShape(12.dp),
            maxLines = 4
        )

        // Navigation buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Back")
            }
            Button(
                onClick = onNext,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = AyurGreen),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Next: Review & Submit")
            }
        }
    }
}

@Composable
fun ReviewSubmitStep(
    species: HerbSpecies?,
    location: Pair<Double, Double>?,
    images: List<android.net.Uri>,
    moisturePercentage: String,
    notes: String,
    qualityGrade: QualityGrade,
    isLoading: Boolean,
    onSubmit: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = White),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "✅ Review & Submit",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = AyurGreen
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Review your collection details before submitting",
                    fontSize = 16.sp,
                    color = AyurCharcoal
                )
            }
        }

        // Species details
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = White),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Species",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = AyurGreen
                )
                Text(
                    text = species?.name ?: "Not selected",
                    fontSize = 14.sp,
                    color = AyurCharcoal
                )
                Text(
                    text = species?.scientificName ?: "",
                    fontSize = 12.sp,
                    color = AyurCharcoal.copy(alpha = 0.7f),
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                )
            }
        }

        // Location details
        if (location != null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Location",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = AyurGreen
                    )
                    Text(
                        text = "Lat: ${location.first}",
                        fontSize = 14.sp,
                        color = AyurCharcoal
                    )
                    Text(
                        text = "Lng: ${location.second}",
                        fontSize = 14.sp,
                        color = AyurCharcoal
                    )
                }
            }
        }

        // Quality metrics
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = White),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Quality Metrics",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = AyurGreen
                )
                Text(
                    text = "Moisture: $moisturePercentage%",
                    fontSize = 14.sp,
                    color = AyurCharcoal
                )
                Text(
                    text = "Grade: ${when (qualityGrade) {
                        QualityGrade.EXCELLENT -> "Excellent"
                        QualityGrade.GOOD -> "Good"
                        QualityGrade.FAIR -> "Fair"
                        QualityGrade.POOR -> "Poor"
                    }}",
                    fontSize = 14.sp,
                    color = AyurCharcoal
                )
                if (notes.isNotEmpty()) {
                    Text(
                        text = "Notes: $notes",
                        fontSize = 14.sp,
                        color = AyurCharcoal
                    )
                }
            }
        }

        // Photos count
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = White),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Photos",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = AyurGreen
                )
                Text(
                    text = "${images.size} photos captured",
                    fontSize = 14.sp,
                    color = AyurCharcoal
                )
            }
        }

        // Submit button
        Button(
            onClick = onSubmit,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = AyurGreen),
            shape = RoundedCornerShape(12.dp),
            enabled = !isLoading
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    color = Color.White,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Submitting...")
            } else {
                Text(
                    text = "Submit Collection",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        // Back button
        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Back to Edit")
        }
    }
}