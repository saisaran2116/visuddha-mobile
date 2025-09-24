package com.example.ayurchain.ui.screens.qr

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.ayurchain.R
import com.example.ayurchain.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QRScannerScreen(
    navController: NavController
) {
    var isScanning by remember { mutableStateOf(true) }
    var showResult by remember { mutableStateOf(false) }
    var scannedData by remember { mutableStateOf("") }
    
    // Simulate QR code scanning
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(2000) // Simulate scanning time
        scannedData = "HERB_001_ASHWAGANDHA_2024" // Demo QR data
        isScanning = false
        showResult = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // Scanner View (Simulated)
        if (isScanning) {
            ScannerView()
        }
        
        // Top Bar
        TopAppBar(
            title = {
                Text(
                    text = "Scan QR Code",
                    color = White,
                    fontWeight = FontWeight.Bold
                )
            },
            navigationIcon = {
                IconButton(
                    onClick = { navController.popBackStack() }
                ) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = White
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Transparent
            )
        )
        
        // Scanning Instructions
        if (isScanning) {
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(8.dp, RoundedCornerShape(16.dp)),
                    colors = CardDefaults.cardColors(containerColor = White),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Filled.QrCodeScanner,
                            contentDescription = "Scanning",
                            modifier = Modifier.size(48.dp),
                            tint = AyurGreen
                        )
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Text(
                            text = "Point your camera at the QR code",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = AyurCharcoal,
                            textAlign = TextAlign.Center
                        )
                        
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        Text(
                            text = "Make sure the QR code is clearly visible within the frame",
                            fontSize = 14.sp,
                            color = AyurCharcoal.copy(alpha = 0.7f),
                            textAlign = TextAlign.Center
                        )
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        // Scanning Animation
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            repeat(3) { index ->
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .background(
                                            AyurGreen,
                                            RoundedCornerShape(4.dp)
                                        )
                                )
                                if (index < 2) {
                                    Spacer(modifier = Modifier.width(4.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
        
        // Result Overlay
        if (showResult) {
            ResultOverlay(
                scannedData = scannedData,
                onViewStory = {
                    navController.navigate("herb_story/$scannedData")
                },
                onScanAgain = {
                    isScanning = true
                    showResult = false
                    scannedData = ""
                }
            )
        }
    }
}

@Composable
fun ScannerView() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // Simulated camera view
        Box(
            modifier = Modifier
                .size(300.dp)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            AyurGreen.copy(alpha = 0.3f),
                            Color.Transparent
                        )
                    ),
                    shape = RoundedCornerShape(16.dp)
                )
        )
        
        // Scanning frame
        Box(
            modifier = Modifier
                .size(250.dp)
                .background(
                    Color.Transparent,
                    RoundedCornerShape(12.dp)
                )
        ) {
            // Corner indicators
            val cornerSize = 20.dp
            val strokeWidth = 3.dp
            
            // Top-left corner
            Box(
                modifier = Modifier
                    .size(cornerSize)
                    .background(
                        AyurGreen,
                        RoundedCornerShape(topStart = 8.dp)
                    )
            )
            
            // Top-right corner
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(cornerSize)
                    .background(
                        AyurGreen,
                        RoundedCornerShape(topEnd = 8.dp)
                    )
            )
            
            // Bottom-left corner
            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .size(cornerSize)
                    .background(
                        AyurGreen,
                        RoundedCornerShape(bottomStart = 8.dp)
                    )
            )
            
            // Bottom-right corner
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .size(cornerSize)
                    .background(
                        AyurGreen,
                        RoundedCornerShape(bottomEnd = 8.dp)
                    )
            )
        }
    }
}

@Composable
fun ResultOverlay(
    scannedData: String,
    onViewStory: () -> Unit,
    onScanAgain: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.8f)),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .shadow(16.dp, RoundedCornerShape(20.dp)),
            colors = CardDefaults.cardColors(containerColor = White),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Success Icon
                Card(
                    modifier = Modifier.size(80.dp),
                    colors = CardDefaults.cardColors(containerColor = StatusGreen),
                    shape = RoundedCornerShape(40.dp)
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Check,
                            contentDescription = "Success",
                            modifier = Modifier.size(40.dp),
                            tint = White
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(20.dp))
                
                Text(
                    text = "QR Code Scanned Successfully!",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = AyurCharcoal,
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "Herb ID: $scannedData",
                    fontSize = 14.sp,
                    color = AyurCharcoal.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Action Buttons
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = onViewStory,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = AyurGreen),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "View Herb Story",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = White
                        )
                    }
                    
                    OutlinedButton(
                        onClick = onScanAgain,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = AyurGreen
                        ),
                        border = androidx.compose.foundation.BorderStroke(2.dp, AyurGreen),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "Scan Another Code",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
