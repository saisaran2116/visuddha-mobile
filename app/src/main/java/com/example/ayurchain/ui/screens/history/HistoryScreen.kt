package com.example.ayurchain.ui.screens.history

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ayurchain.R
import com.example.ayurchain.data.model.HerbCollection
import com.example.ayurchain.data.model.SyncStatus
import com.example.ayurchain.navigation.Screen
import com.example.ayurchain.ui.theme.*
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(
    navController: androidx.navigation.NavController
) {
    var collections by remember { mutableStateOf(getMockCollections()) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("All") }
    var showFilters by remember { mutableStateOf(false) }
    var showWelcome by remember { mutableStateOf(false) }
    var selectedCollection by remember { mutableStateOf<HerbCollection?>(null) }

    // Animation triggers
    LaunchedEffect(Unit) {
        delay(300)
        showWelcome = true
    }

    val filterOptions = listOf("All", "Synced", "Pending", "Failed", "Syncing")
    val filteredCollections = collections.filter { collection ->
        val matchesSearch = collection.herbSpecies.contains(searchQuery, ignoreCase = true) ||
                (collection.locationName?.contains(searchQuery, ignoreCase = true) ?: false)
        val matchesFilter = when (selectedFilter) {
            "All" -> true
            "Synced" -> collection.syncStatus == SyncStatus.SYNCED
            "Pending" -> collection.syncStatus == SyncStatus.PENDING
            "Failed" -> collection.syncStatus == SyncStatus.ERROR
            "Syncing" -> collection.syncStatus == SyncStatus.SYNCING
            else -> true
        }
        matchesSearch && matchesFilter
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Collection History",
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
                    IconButton(onClick = { showFilters = !showFilters }) {
                        Icon(
                            imageVector = Icons.Default.FilterList,
                            contentDescription = "Filters",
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
            // Search and filter section
            AnimatedVisibility(
                visible = showWelcome,
                enter = slideInVertically() + fadeIn()
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .shadow(4.dp, RoundedCornerShape(16.dp)),
                    colors = CardDefaults.cardColors(containerColor = White),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Search field
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            label = { Text("Search collections...") },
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

                        // Filter chips
                        AnimatedVisibility(visible = showFilters) {
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                items(filterOptions) { filter ->
                                    FilterChip(
                                        onClick = { selectedFilter = filter },
                                        label = { Text(filter) },
                                        selected = selectedFilter == filter,
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = AyurGreen,
                                            selectedLabelColor = Color.White
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Stats summary
            AnimatedVisibility(
                visible = showWelcome,
                enter = slideInVertically() + fadeIn()
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .shadow(4.dp, RoundedCornerShape(16.dp)),
                    colors = CardDefaults.cardColors(containerColor = White),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        StatItem(
                            title = "Total",
                            value = collections.size.toString(),
                            color = AyurGreen
                        )
                        StatItem(
                            title = "Synced",
                            value = collections.count { it.syncStatus == SyncStatus.SYNCED }.toString(),
                            color = StatusGreen
                        )
                        StatItem(
                            title = "Pending",
                            value = collections.count { it.syncStatus == SyncStatus.PENDING }.toString(),
                            color = StatusOrange
                        )
                    }
                }
            }

            // Collections list
            if (filteredCollections.isEmpty()) {
                AnimatedVisibility(
                    visible = showWelcome,
                    enter = scaleIn() + fadeIn()
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .shadow(4.dp, RoundedCornerShape(16.dp)),
                        colors = CardDefaults.cardColors(containerColor = White),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "📋",
                                fontSize = 48.sp
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "No collections found",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = AyurCharcoal
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Try adjusting your search or filters",
                                fontSize = 14.sp,
                                color = AyurCharcoal.copy(alpha = 0.7f)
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
                    items(filteredCollections) { collection ->
                        AnimatedVisibility(
                            visible = showWelcome,
                            enter = slideInVertically() + fadeIn()
                        ) {
                            HistoryCollectionCard(
                                collection = collection,
                                onClick = { selectedCollection = collection }
                            )
                        }
                    }
                }
            }
        }
    }

    // Collection detail dialog
    if (selectedCollection != null) {
        CollectionDetailDialog(
            collection = selectedCollection!!,
            onDismiss = { selectedCollection = null }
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
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )
        Text(
            text = title,
            fontSize = 12.sp,
            color = AyurCharcoal.copy(alpha = 0.7f)
        )
    }
}

@Composable
fun HistoryCollectionCard(
    collection: HerbCollection,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = White),
        shape = RoundedCornerShape(12.dp),
        onClick = onClick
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
                    color = AyurGreen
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
            
            // Blockchain hash if synced
            if (collection.syncStatus == SyncStatus.SYNCED && !collection.blockchainHash.isNullOrEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.Link,
                        contentDescription = "Blockchain",
                        tint = StatusGreen,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Blockchain: ${(collection.blockchainHash ?: "").take(10)}...",
                        fontSize = 12.sp,
                        color = StatusGreen
                    )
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

@Composable
fun CollectionDetailDialog(
    collection: HerbCollection,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = collection.herbSpecies,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = AyurGreen
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Scientific Name: ${collection.herbSpecies}",
                    fontSize = 14.sp,
                    color = AyurCharcoal
                )
                Text(
                    text = "Collection Date: ${formatDate(collection.createdAt)}",
                    fontSize = 14.sp,
                    color = AyurCharcoal
                )
                Text(
                    text = "Location: ${collection.locationName}",
                    fontSize = 14.sp,
                    color = AyurCharcoal
                )
                Text(
                    text = "Coordinates: ${collection.latitude}, ${collection.longitude}",
                    fontSize = 14.sp,
                    color = AyurCharcoal
                )
                Text(
                    text = "Quantity: ${collection.quantity} kg",
                    fontSize = 14.sp,
                    color = AyurCharcoal
                )
                Text(
                    text = "Moisture: ${collection.moisturePercentage}%",
                    fontSize = 14.sp,
                    color = AyurCharcoal
                )
                Text(
                    text = "Quality Grade: ${collection.qualityGrade}",
                    fontSize = 14.sp,
                    color = AyurCharcoal
                )
                if (!collection.notes.isNullOrEmpty()) {
                    Text(
                        text = "Notes: ${collection.notes}",
                        fontSize = 14.sp,
                        color = AyurCharcoal
                    )
                }
                if (!collection.blockchainHash.isNullOrEmpty()) {
                    Text(
                        text = "Blockchain Hash: ${collection.blockchainHash}",
                        fontSize = 14.sp,
                        color = StatusGreen
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = AyurGreen)
            ) {
                Text("Close")
            }
        }
    )
}

private fun getMockCollections(): List<HerbCollection> {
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
            syncStatus = SyncStatus.SYNCED,
            blockchainHash = "0x1234567890abcdef"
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
            syncStatus = SyncStatus.PENDING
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
            syncStatus = SyncStatus.SYNCED,
            blockchainHash = "0xabcdef1234567890"
        ),
        HerbCollection(
            id = "4",
            userId = "user1",
            herbSpecies = "Amla",
            latitude = 26.9124,
            longitude = 75.7873,
            locationName = "Jaipur, India",
            photos = listOf("photo7.jpg"),
            moisturePercentage = 18.7,
            quantity = 4.1,
            notes = "Fresh fruits collected from wild trees",
            qualityGrade = com.example.ayurchain.data.model.QualityGrade.EXCELLENT,
            createdAt = System.currentTimeMillis() - 345600000, // 4 days ago
            syncStatus = SyncStatus.ERROR
        )
    )
}

private fun formatDate(timestamp: Long): String {
    val formatter = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
    return formatter.format(Date(timestamp))
}