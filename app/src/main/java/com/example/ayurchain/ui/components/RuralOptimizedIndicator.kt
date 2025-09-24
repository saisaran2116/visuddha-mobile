package com.example.ayurchain.ui.components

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ayurchain.data.service.NetworkState
import com.example.ayurchain.data.service.SyncMethod
import com.example.ayurchain.ui.theme.*

@Composable
fun RuralOptimizedIndicator(
    networkState: NetworkState,
    syncMethod: SyncMethod,
    pendingCount: Int,
    modifier: Modifier = Modifier
) {
    val isVisible by remember { mutableStateOf(true) }
    
    AnimatedVisibility(
        visible = isVisible,
        enter = slideInVertically(
            initialOffsetY = { -it },
            animationSpec = tween(500, easing = EaseOutCubic)
        ) + fadeIn(animationSpec = tween(500))
    ) {
        Card(
            modifier = modifier
                .fillMaxWidth()
                .shadow(4.dp, RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(
                containerColor = when (networkState) {
                    is NetworkState.Connected -> {
                        when {
                            networkState.isRural -> AyurOrange.copy(alpha = 0.1f)
                            networkState.isLowBandwidth -> StatusOrange.copy(alpha = 0.1f)
                            else -> StatusGreen.copy(alpha = 0.1f)
                        }
                    }
                    is NetworkState.Disconnected -> StatusRed.copy(alpha = 0.1f)
                }
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Network Status Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = getNetworkIcon(networkState),
                            contentDescription = "Network Status",
                            modifier = Modifier.size(20.dp),
                            tint = getNetworkColor(networkState)
                        )
                        
                        Text(
                            text = getNetworkStatusText(networkState),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = getNetworkColor(networkState)
                        )
                    }
                    
                    // Sync Method Badge
                    SyncMethodBadge(syncMethod = syncMethod)
                }
                
                // Rural Environment Info
                if (networkState is NetworkState.Connected && networkState.isRural) {
                    RuralEnvironmentInfo(
                        isLowBandwidth = networkState.isLowBandwidth,
                        syncMethod = syncMethod
                    )
                }
                
                // Pending Sync Info
                if (pendingCount > 0) {
                    PendingSyncInfo(
                        pendingCount = pendingCount,
                        syncMethod = syncMethod
                    )
                }
                
                // Network Quality Indicator
                NetworkQualityIndicator(networkState = networkState)
            }
        }
    }
}

@Composable
fun SyncMethodBadge(
    syncMethod: SyncMethod,
    modifier: Modifier = Modifier
) {
    val (text, color, icon) = when (syncMethod) {
        SyncMethod.INTERNET -> Triple("Internet", StatusGreen, Icons.Filled.Wifi)
        SyncMethod.SMS -> Triple("SMS", AyurOrange, Icons.Filled.Sms)
        SyncMethod.HYBRID -> Triple("Hybrid", AyurGreen, Icons.Filled.Sync)
    }
    
    Surface(
        modifier = modifier,
        color = color.copy(alpha = 0.2f),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = text,
                modifier = Modifier.size(12.dp),
                tint = color
            )
            Text(
                text = text,
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium,
                color = color
            )
        }
    }
}

@Composable
fun RuralEnvironmentInfo(
    isLowBandwidth: Boolean,
    syncMethod: SyncMethod,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = Icons.Filled.LocationOn,
            contentDescription = "Rural Area",
            modifier = Modifier.size(16.dp),
            tint = AyurOrange
        )
        
        Text(
            text = when {
                isLowBandwidth && syncMethod == SyncMethod.SMS -> 
                    "Rural area detected. Using SMS for reliable sync."
                isLowBandwidth -> 
                    "Low bandwidth detected. SMS sync recommended."
                else -> 
                    "Rural area detected. Optimized for local conditions."
            },
            fontSize = 12.sp,
            color = AyurCharcoal.copy(alpha = 0.8f),
            lineHeight = 16.sp
        )
    }
}

@Composable
fun PendingSyncInfo(
    pendingCount: Int,
    syncMethod: SyncMethod,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = Icons.Filled.Upload,
            contentDescription = "Pending Sync",
            modifier = Modifier.size(16.dp),
            tint = StatusOrange
        )
        
        Text(
            text = when (syncMethod) {
                SyncMethod.SMS -> "$pendingCount collections pending SMS sync"
                SyncMethod.INTERNET -> "$pendingCount collections pending internet sync"
                SyncMethod.HYBRID -> "$pendingCount collections pending sync"
            },
            fontSize = 12.sp,
            color = StatusOrange,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun NetworkQualityIndicator(
    networkState: NetworkState,
    modifier: Modifier = Modifier
) {
    val qualityScore = when (networkState) {
        is NetworkState.Connected -> {
            when (networkState.type) {
                com.example.ayurchain.data.service.NetworkType.WIFI -> 90
                com.example.ayurchain.data.service.NetworkType.ETHERNET -> 95
                com.example.ayurchain.data.service.NetworkType.CELLULAR -> {
                    when {
                        networkState.isLowBandwidth -> 30
                        networkState.isRural -> 40
                        else -> 70
                    }
                }
            }
        }
        is NetworkState.Disconnected -> 0
    }
    
    val qualityColor = when {
        qualityScore >= 80 -> StatusGreen
        qualityScore >= 60 -> AyurGreen
        qualityScore >= 40 -> StatusOrange
        else -> StatusRed
    }
    
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Connection Quality:",
            fontSize = 11.sp,
            color = AyurCharcoal.copy(alpha = 0.7f)
        )
        
        // Quality bars
        Row(
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            repeat(5) { index ->
                Box(
                    modifier = Modifier
                        .size(width = 8.dp, height = 4.dp)
                        .background(
                            color = if (index < (qualityScore / 20)) qualityColor else AyurLightGrey,
                            shape = RoundedCornerShape(2.dp)
                        )
                )
            }
        }
        
        Text(
            text = "$qualityScore%",
            fontSize = 11.sp,
            color = qualityColor,
            fontWeight = FontWeight.Medium
        )
    }
}

private fun getNetworkIcon(networkState: NetworkState): ImageVector {
    return when (networkState) {
        is NetworkState.Connected -> {
            when (networkState.type) {
                com.example.ayurchain.data.service.NetworkType.WIFI -> Icons.Filled.Wifi
                com.example.ayurchain.data.service.NetworkType.CELLULAR -> Icons.Filled.SignalCellular4Bar
                com.example.ayurchain.data.service.NetworkType.ETHERNET -> Icons.Filled.Wifi
            }
        }
        is NetworkState.Disconnected -> Icons.Filled.SignalWifiOff
    }
}

private fun getNetworkColor(networkState: NetworkState): Color {
    return when (networkState) {
        is NetworkState.Connected -> {
            when {
                networkState.isRural -> AyurOrange
                networkState.isLowBandwidth -> StatusOrange
                else -> StatusGreen
            }
        }
        is NetworkState.Disconnected -> StatusRed
    }
}

private fun getNetworkStatusText(networkState: NetworkState): String {
    return when (networkState) {
        is NetworkState.Connected -> {
            when (networkState.type) {
                com.example.ayurchain.data.service.NetworkType.WIFI -> "WiFi Connected"
                com.example.ayurchain.data.service.NetworkType.CELLULAR -> {
                    when {
                        networkState.isRural -> "Rural Cellular"
                        networkState.isLowBandwidth -> "Low Bandwidth"
                        else -> "Cellular Connected"
                    }
                }
                com.example.ayurchain.data.service.NetworkType.ETHERNET -> "Ethernet Connected"
            }
        }
        is NetworkState.Disconnected -> "Offline Mode"
    }
}
