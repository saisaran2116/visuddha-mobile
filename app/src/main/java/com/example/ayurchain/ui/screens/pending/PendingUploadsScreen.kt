package com.example.ayurchain.ui.screens.pending

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ayurchain.R
import com.example.ayurchain.data.model.HerbCollection
import com.example.ayurchain.data.model.SyncStatus
import com.example.ayurchain.navigation.Screen
import com.example.ayurchain.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PendingUploadsScreen(
    navController: androidx.navigation.NavController
) {
    var pendingCollections by remember { mutableStateOf(getMockPendingCollections()) }
    var isSyncing by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf<HerbCollection?>(null) }
    var showWelcome by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    // Animation triggers
    LaunchedEffect(Unit) {
        delay(300)
        showWelcome = true
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Pending Uploads",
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
                actions = {
                    IconButton(
                        onClick = {
                            isSyncing = true
                            // TODO: Trigger sync
                            coroutineScope.launch {
                                delay(3000)
                                isSyncing = false
                            }
                        },
                        enabled = !isSyncing && pendingCollections.any { it.syncStatus == SyncStatus.PENDING }
                    ) {
                        if (isSyncing) {
                            CircularProgressIndicator(
                                color = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Default.Sync,
                                contentDescription = "Sync All",
                                tint = Color.White
                            )
                        }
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
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            AyurBeige,
                            AyurBeige.copy(alpha = 0.8f)
                        )
                    )
                )
                .padding(paddingValues)
        ) {
            // Stats header
            AnimatedVisibility(
                visible = showWelcome,
                enter = slideInVertically() + fadeIn()
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .shadow(4.dp, RoundedCornerShape(16.dp)),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        StatItem(
                            title = "Pending",
                            value = pendingCollections.count { it.syncStatus == SyncStatus.PENDING }.toString(),
                            color = StatusOrange
                        )
                        StatItem(
                            title = "Syncing",
                            value = pendingCollections.count { it.syncStatus == SyncStatus.SYNCING }.toString(),
                            color = AyurGreen
                        )
                        StatItem(
                            title = "Failed",
                            value = pendingCollections.count { it.syncStatus == SyncStatus.ERROR }.toString(),
                            color = StatusRed
                        )
                    }
                }
            }

            // Collections list
            if (pendingCollections.isEmpty()) {
                AnimatedVisibility(
                    visible = showWelcome,
                    enter = scaleIn() + fadeIn()
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .shadow(4.dp, RoundedCornerShape(16.dp)),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "🎉",
                                fontSize = 48.sp
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "All synced!",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = AyurGreen
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "No pending uploads",
                                fontSize = 16.sp,
                                color = AyurCharcoal,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(pendingCollections) { collection ->
                        AnimatedVisibility(
                            visible = showWelcome,
                            enter = slideInVertically() + fadeIn()
                        ) {
                            PendingCollectionCard(
                                collection = collection,
                                onRetry = {
                                    // TODO: Retry sync for specific collection
                                },
                                onDelete = {
                                    showDeleteDialog = collection
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    // Delete confirmation dialog
    if (showDeleteDialog != null) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = null },
            title = {
                Text(
                    text = "Delete Collection",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            },
            text = {
                Text(
                    text = "Are you sure you want to delete this collection? This action cannot be undone.",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        pendingCollections = pendingCollections.filter { it != showDeleteDialog }
                        showDeleteDialog = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = StatusRed)
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = null }) {
                    Text("Cancel", color = MaterialTheme.colorScheme.onSurface)
                }
            }
        )
    }
}

@Composable
fun StatItem(
    title: String,
    value: String,
    color: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )
        Text(
            text = title,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )
    }
}

@Composable
fun PendingCollectionCard(
    collection: HerbCollection,
    onRetry: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Header with status
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = collection.herbSpecies,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                StatusChip(status = collection.syncStatus)
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Collection details
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Date: ${formatDate(collection.createdAt)}",
                        fontSize = 12.sp,
                        color = AyurCharcoal.copy(alpha = 0.7f)
                    )
                    Text(
                        text = "Quantity: ${collection.quantity} kg",
                        fontSize = 12.sp,
                        color = AyurCharcoal.copy(alpha = 0.7f)
                    )
                }
                Column {
                    Text(
                        text = "Moisture: ${collection.moisturePercentage}%",
                        fontSize = 12.sp,
                        color = AyurCharcoal.copy(alpha = 0.7f)
                    )
                    Text(
                        text = "Photos: ${collection.photos.size}",
                        fontSize = 12.sp,
                        color = AyurCharcoal.copy(alpha = 0.7f)
                    )
                }
            }
            
            // Location
            if (!collection.locationName.isNullOrEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.LocationOn,
                        contentDescription = "Location",
                        tint = AyurCharcoal.copy(alpha = 0.7f),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = collection.locationName ?: "",
                        fontSize = 12.sp,
                        color = AyurCharcoal.copy(alpha = 0.7f)
                    )
                }
            }
            
            // Notes
            if (!collection.notes.isNullOrEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = collection.notes,
                    fontSize = 12.sp,
                    color = AyurCharcoal,
                    maxLines = 2
                )
            }
            
            // Action buttons
            if (collection.syncStatus == SyncStatus.ERROR || collection.syncStatus == SyncStatus.PENDING) {
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = onRetry,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = AyurGreen
                        ),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(
                            Icons.Default.Refresh,
                            contentDescription = "Retry",
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Retry")
                    }
                    OutlinedButton(
                        onClick = onDelete,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = StatusRed
                        ),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(
                            Icons.Default.Delete,
                            contentDescription = "Delete",
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Delete")
                    }
                }
            }
        }
    }
}

@Composable
fun StatusChip(status: SyncStatus) {
    val (backgroundColor, textColor, icon) = when (status) {
        SyncStatus.SYNCED -> Triple(
            StatusGreen.copy(alpha = 0.1f),
            StatusGreen,
            Icons.Default.CheckCircle
        )
        SyncStatus.PENDING -> Triple(
            StatusOrange.copy(alpha = 0.1f),
            StatusOrange,
            Icons.Default.Schedule
        )
        SyncStatus.SYNCING -> Triple(
            AyurGreen.copy(alpha = 0.1f),
            AyurGreen,
            Icons.Default.Sync
        )
        SyncStatus.ERROR -> Triple(
            StatusRed.copy(alpha = 0.1f),
            StatusRed,
            Icons.Default.Error
        )
    }

    Surface(
        color = backgroundColor,
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = textColor,
                modifier = Modifier.size(12.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = when (status) {
                    SyncStatus.SYNCED -> "Synced"
                    SyncStatus.PENDING -> "Pending"
                    SyncStatus.SYNCING -> "Syncing"
                    SyncStatus.ERROR -> "Failed"
                },
                fontSize = 10.sp,
                color = textColor,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

private fun getMockPendingCollections(): List<HerbCollection> {
    return listOf(
        HerbCollection(
            id = "1",
            userId = "user1",
            herbSpecies = "Ashwagandha",
            latitude = 28.6139,
            longitude = 77.2090,
            locationName = "Delhi, India",
            photos = listOf("photo1.jpg", "photo2.jpg"),
            moisturePercentage = 12.5,
            quantity = 2.5,
            notes = "High quality roots collected from organic farm",
            qualityGrade = com.example.ayurchain.data.model.QualityGrade.EXCELLENT,
            createdAt = System.currentTimeMillis() - 86400000, // 1 day ago
            syncStatus = SyncStatus.PENDING
        ),
        HerbCollection(
            id = "2",
            userId = "user1",
            herbSpecies = "Tulsi",
            latitude = 19.0760,
            longitude = 72.8777,
            locationName = "Mumbai, India",
            photos = listOf("photo3.jpg"),
            moisturePercentage = 8.2,
            quantity = 1.8,
            notes = "Fresh leaves collected in morning",
            qualityGrade = com.example.ayurchain.data.model.QualityGrade.GOOD,
            createdAt = System.currentTimeMillis() - 172800000, // 2 days ago
            syncStatus = SyncStatus.ERROR
        ),
        HerbCollection(
            id = "3",
            userId = "user1",
            herbSpecies = "Neem",
            latitude = 12.9716,
            longitude = 77.5946,
            locationName = "Bangalore, India",
            photos = listOf("photo4.jpg", "photo5.jpg", "photo6.jpg"),
            moisturePercentage = 15.3,
            quantity = 3.2,
            notes = "Leaves and bark collected from mature tree",
            qualityGrade = com.example.ayurchain.data.model.QualityGrade.GOOD,
            createdAt = System.currentTimeMillis() - 259200000, // 3 days ago
            syncStatus = SyncStatus.SYNCING
        )
    )
}

private fun formatDate(timestamp: Long): String {
    val formatter = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
    return formatter.format(Date(timestamp))
}
