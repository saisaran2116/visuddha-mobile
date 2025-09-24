package com.example.ayurchain.ui.screens.dashboard

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Upload
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Language
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ayurchain.R
import com.example.ayurchain.navigation.Screen
import com.example.ayurchain.ui.theme.*
import com.example.ayurchain.ui.components.RuralOptimizedIndicator
import com.example.ayurchain.data.service.NetworkState
import com.example.ayurchain.data.service.SyncMethod
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    navController: androidx.navigation.NavController
) {
    var isOnline by remember { mutableStateOf(true) }
    var pendingCount by remember { mutableStateOf(3) }
    var showWelcome by remember { mutableStateOf(false) }
    var showActions by remember { mutableStateOf(false) }
    var showStats by remember { mutableStateOf(false) }
    
    // Rural environment simulation
    var networkState by remember { 
        mutableStateOf(
            NetworkState.Connected(
                type = com.example.ayurchain.data.service.NetworkType.CELLULAR,
                isLowBandwidth = true,
                isRural = true
            )
        ) 
    }
    var syncMethod by remember { mutableStateOf(SyncMethod.SMS) }

    // Animation triggers
    LaunchedEffect(Unit) {
        delay(300)
        showWelcome = true
        delay(200)
        showActions = true
        delay(200)
        showStats = true
    }

    Scaffold(
        topBar = {
            ModernTopBar(
                isOnline = isOnline,
                onProfileClick = { navController.navigate(Screen.Profile.route) },
                onNotificationClick = { navController.navigate(Screen.Notifications.route) }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            AyurBeige,
                            AyurBeige.copy(alpha = 0.8f)
                        )
                    )
                )
                .padding(paddingValues),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            contentPadding = PaddingValues(20.dp)
        ) {
            // Rural Environment Indicator
            item {
                RuralOptimizedIndicator(
                    networkState = networkState,
                    syncMethod = syncMethod,
                    pendingCount = pendingCount
                )
            }

            // Welcome section with animation
            item {
                AnimatedVisibility(
                    visible = showWelcome,
                    enter = slideInVertically() + fadeIn()
                ) {
                    WelcomeCard()
                }
            }

            // Stats section
            item {
                AnimatedVisibility(
                    visible = showStats,
                    enter = slideInVertically() + fadeIn()
                ) {
                    StatsSection(
                        totalCollections = 12,
                        syncedCollections = 9,
                        pendingCollections = pendingCount
                    )
                }
            }

            // Main action buttons with staggered animation
            item {
                AnimatedVisibility(
                    visible = showActions,
                    enter = slideInVertically() + fadeIn()
                ) {
                    Column {
                        Text(
                            text = "Quick Actions",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                        
                        // Primary actions row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            ModernActionButton(
                                title = stringResource(id = R.string.nav_new_collection),
                                icon = Icons.Default.Add,
                                gradient = Brush.linearGradient(
                                    colors = listOf(AyurGreen, AyurGreenLight)
                                ),
                                modifier = Modifier.weight(1f)
                            ) {
                                navController.navigate(Screen.CollectionFlow.route)
                            }

                            ModernActionButton(
                                title = stringResource(id = R.string.nav_pending_uploads),
                                icon = Icons.Default.Upload,
                                gradient = Brush.linearGradient(
                                    colors = listOf(AyurOrange, AyurOrange.copy(alpha = 0.8f))
                                ),
                                modifier = Modifier.weight(1f),
                                badgeCount = pendingCount
                            ) {
                                navController.navigate(Screen.PendingUploads.route)
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        // Secondary actions row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            ModernActionButton(
                                title = stringResource(id = R.string.nav_history),
                                icon = Icons.Default.History,
                                gradient = Brush.linearGradient(
                                    colors = listOf(AyurGreenLight, AyurGreen.copy(alpha = 0.8f))
                                ),
                                modifier = Modifier.weight(1f)
                            ) {
                                navController.navigate(Screen.History.route)
                            }

                            ModernActionButton(
                                title = stringResource(id = R.string.nav_profile),
                                icon = Icons.Default.Settings,
                                gradient = Brush.linearGradient(
                                    colors = listOf(AyurCharcoal, AyurCharcoal.copy(alpha = 0.8f))
                                ),
                                modifier = Modifier.weight(1f)
                            ) {
                                navController.navigate(Screen.Profile.route)
                            }
                        }
                    }
                }
            }

            // Recent activity section
            item {
                AnimatedVisibility(
                    visible = showStats,
                    enter = slideInVertically() + fadeIn()
                ) {
                    RecentActivitySection()
                }
            }
        }
    }
}

@Composable
fun ModernTopBar(
    isOnline: Boolean,
    onProfileClick: () -> Unit,
    onNotificationClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = AyurGreen,
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Viśuddha",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.width(12.dp))
                // Connectivity indicator with animation
                val infiniteTransition = rememberInfiniteTransition(label = "pulse")
                val alpha by infiniteTransition.animateFloat(
                    initialValue = 0.3f,
                    targetValue = 1f,
                    animationSpec = infiniteRepeatable(
                        animation = tween(1000),
                        repeatMode = RepeatMode.Reverse
                    ),
                    label = "pulse"
                )
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .background(
                            color = if (isOnline) StatusGreen else StatusRed,
                            shape = CircleShape
                        )
                        .alpha(alpha)
                )
            }
            
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(onClick = onNotificationClick) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "Notifications",
                        tint = Color.White
                    )
                }
                IconButton(onClick = onProfileClick) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Profile",
                        tint = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun WelcomeCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(8.dp, RoundedCornerShape(20.dp)),
        colors = CardDefaults.cardColors(containerColor = White),
        shape = RoundedCornerShape(20.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            AyurGreen.copy(alpha = 0.1f),
                            AyurBeige.copy(alpha = 0.3f)
                        )
                    )
                )
                .padding(24.dp)
        ) {
            Column {
                Text(
                    text = "🌿 Welcome back!",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = AyurGreen
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Ready to record your next herb collection?",
                    fontSize = 16.sp,
                    color = AyurCharcoal,
                    lineHeight = 22.sp
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Today's Goal: ",
                        fontSize = 14.sp,
                        color = AyurCharcoal.copy(alpha = 0.7f)
                    )
                    Text(
                        text = "3 collections",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = AyurGreen
                    )
                }
            }
        }
    }
}

@Composable
fun StatsSection(
    totalCollections: Int,
    syncedCollections: Int,
    pendingCollections: Int
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StatCard(
            title = "Total",
            value = totalCollections.toString(),
            color = AyurGreen,
            modifier = Modifier.weight(1f)
        )
        StatCard(
            title = "Synced",
            value = syncedCollections.toString(),
            color = StatusGreen,
            modifier = Modifier.weight(1f)
        )
        StatCard(
            title = "Pending",
            value = pendingCollections.toString(),
            color = StatusOrange,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun StatCard(
    title: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.shadow(4.dp, RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = title,
                fontSize = 12.sp,
                color = AyurCharcoal.copy(alpha = 0.7f)
            )
        }
    }
}

@Composable
fun ModernActionButton(
    title: String,
    icon: ImageVector,
    gradient: Brush,
    modifier: Modifier = Modifier,
    badgeCount: Int? = null,
    onClick: () -> Unit
) {
    var isPressed by remember { mutableStateOf(false) }
    
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.95f else 1f,
        animationSpec = tween(100),
        label = "scale"
    )
    
    Card(
        modifier = modifier
            .scale(scale)
            .height(140.dp) // Fixed height for all cards
            .shadow(6.dp, RoundedCornerShape(20.dp)),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(20.dp),
        onClick = {
            isPressed = true
            onClick()
        }
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(gradient)
                .padding(20.dp)
        ) {
            // Badge overlay positioned at top-right
            badgeCount?.let { count ->
                if (count > 0) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .background(
                                color = StatusRed,
                                shape = CircleShape
                            )
                            .padding(6.dp)
                    ) {
                        Text(
                            text = count.toString(),
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .background(
                            color = Color.White.copy(alpha = 0.2f),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                Text(
                    text = title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun RecentActivitySection() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = White),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "Recent Activity",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = AyurCharcoal
            )
            Spacer(modifier = Modifier.height(16.dp))
            
            // Empty state with illustration
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "🌱",
                    fontSize = 48.sp
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "No recent collections",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = AyurCharcoal
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Start by recording your first herb collection",
                    fontSize = 14.sp,
                    color = AyurCharcoal.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
