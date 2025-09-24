package com.example.ayurchain.ui.screens.role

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
import androidx.compose.ui.graphics.vector.ImageVector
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
fun RoleSelectionScreen(
    navController: NavController
) {
    var showWelcome by remember { mutableStateOf(false) }
    
    // Animation triggers
    LaunchedEffect(Unit) {
        showWelcome = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Welcome Animation
            AnimatedVisibility(
                visible = showWelcome,
                enter = slideInVertically(
                    initialOffsetY = { -it },
                    animationSpec = tween(800, easing = EaseOutCubic)
                ) + fadeIn(animationSpec = tween(800))
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // App Logo/Icon
                    Card(
                        modifier = Modifier
                            .size(120.dp)
                            .shadow(8.dp, RoundedCornerShape(60.dp)),
                        colors = CardDefaults.cardColors(containerColor = AyurGreen),
                        shape = RoundedCornerShape(60.dp)
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Eco,
                                contentDescription = "Viśuddha Logo",
                                modifier = Modifier.size(60.dp),
                                tint = White
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                Text(
                    text = "Welcome to Viśuddha",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center
                )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Text(
                        text = "Trace Your Herbs, Trust Your Source",
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                        textAlign = TextAlign.Center
                    )
                    
                    Spacer(modifier = Modifier.height(48.dp))
                }
            }
            
            // Role Selection Cards
            AnimatedVisibility(
                visible = showWelcome,
                enter = slideInVertically(
                    initialOffsetY = { it },
                    animationSpec = tween(800, delayMillis = 400, easing = EaseOutCubic)
                ) + fadeIn(animationSpec = tween(800, delayMillis = 400))
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Farmer Login Card
                    RoleSelectionCard(
                        title = "Farmer/Collector",
                        description = "Login to record your herb collections and track your harvests",
                        icon = Icons.Filled.Person,
                        backgroundColor = AyurGreen,
                        onClick = {
                            android.util.Log.d("RoleSelection", "Farmer button clicked!")
                            try {
                                navController.navigate("login")
                                android.util.Log.d("RoleSelection", "Navigation to login successful")
                            } catch (e: Exception) {
                                // Log error for debugging
                                android.util.Log.e("RoleSelection", "Navigation error: ${e.message}")
                            }
                        }
                    )
                    
                    // Consumer QR Scanner Card
                    RoleSelectionCard(
                        title = "Consumer",
                        description = "Scan QR codes to trace the journey of your herbs from farm to you",
                        icon = Icons.Filled.QrCodeScanner,
                        backgroundColor = AyurOrange,
                        onClick = {
                            android.util.Log.d("RoleSelection", "Consumer button clicked!")
                            try {
                                navController.navigate("qr_scanner")
                                android.util.Log.d("RoleSelection", "Navigation to QR scanner successful")
                            } catch (e: Exception) {
                                // Log error for debugging
                                android.util.Log.e("RoleSelection", "Navigation error: ${e.message}")
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun RoleSelectionCard(
    title: String,
    description: String,
    icon: ImageVector,
    backgroundColor: Color,
    onClick: () -> Unit
) {
            Button(
                onClick = {
                    android.util.Log.d("RoleSelection", "Button clicked: $title")
                    onClick()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurface
                ),
                shape = RoundedCornerShape(16.dp),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 4.dp,
                    pressedElevation = 8.dp
                )
            ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon
            Card(
                modifier = Modifier.size(60.dp),
                colors = CardDefaults.cardColors(containerColor = backgroundColor),
                shape = RoundedCornerShape(30.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        modifier = Modifier.size(30.dp),
                        tint = White
                    )
                }
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            // Content
            Column(
                modifier = Modifier.weight(1f)
            ) {
                        Text(
                            text = title,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = description,
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                            lineHeight = 20.sp
                        )
            }
            
            // Arrow
            Icon(
                imageVector = Icons.Filled.KeyboardArrowRight,
                contentDescription = "Navigate",
                modifier = Modifier.size(24.dp),
                tint = backgroundColor
            )
        }
    }
}
