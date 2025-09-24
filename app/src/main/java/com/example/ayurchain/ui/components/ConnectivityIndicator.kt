package com.example.ayurchain.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Upload
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SignalWifi4Bar
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ayurchain.R
import com.example.ayurchain.data.model.SyncStatus
import com.example.ayurchain.ui.theme.*

@Composable
fun ConnectivityIndicator(
    isOnline: Boolean,
    modifier: Modifier = Modifier
) {
    val connectivityData = if (isOnline) {
        ConnectivityData(
            icon = Icons.Default.SignalWifi4Bar,
            text = stringResource(id = R.string.online),
            backgroundColor = StatusGreen.copy(alpha = 0.1f),
            textColor = StatusGreen
        )
    } else {
        ConnectivityData(
            icon = Icons.Default.Error,
            text = stringResource(id = R.string.offline),
            backgroundColor = StatusRed.copy(alpha = 0.1f),
            textColor = StatusRed
        )
    }

    Surface(
        modifier = modifier,
        color = connectivityData.backgroundColor,
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = connectivityData.icon,
                contentDescription = connectivityData.text,
                tint = connectivityData.textColor,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = connectivityData.text,
                color = connectivityData.textColor,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun SyncStatusIndicator(
    status: SyncStatus,
    modifier: Modifier = Modifier
) {
    val syncData = when (status) {
        SyncStatus.SYNCED -> SyncData(
            icon = Icons.Default.CheckCircle,
            text = stringResource(id = R.string.synced),
            backgroundColor = StatusGreen.copy(alpha = 0.1f),
            textColor = StatusGreen
        )
        SyncStatus.PENDING -> SyncData(
            icon = Icons.Default.Upload,
            text = stringResource(id = R.string.pending),
            backgroundColor = StatusOrange.copy(alpha = 0.1f),
            textColor = StatusOrange
        )
        SyncStatus.ERROR -> SyncData(
            icon = Icons.Default.Error,
            text = stringResource(id = R.string.error),
            backgroundColor = StatusRed.copy(alpha = 0.1f),
            textColor = StatusRed
        )
        SyncStatus.SYNCING -> SyncData(
            icon = Icons.Default.Refresh,
            text = stringResource(id = R.string.sync_pending),
            backgroundColor = AyurGreen.copy(alpha = 0.1f),
            textColor = AyurGreen
        )
    }

    Surface(
        modifier = modifier,
        color = syncData.backgroundColor,
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = syncData.icon,
                contentDescription = syncData.text,
                tint = syncData.textColor,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = syncData.text,
                color = syncData.textColor,
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

data class ConnectivityData(
    val icon: ImageVector,
    val text: String,
    val backgroundColor: Color,
    val textColor: Color
)

data class SyncData(
    val icon: ImageVector,
    val text: String,
    val backgroundColor: Color,
    val textColor: Color
)

