package com.example.ayurchain.ui.screens.story

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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
fun HerbStoryScreen(
    navController: NavController,
    herbId: String
) {
    var showContent by remember { mutableStateOf(false) }
    
    // Animation trigger
    LaunchedEffect(Unit) {
        showContent = true
    }
    
    // Demo herb story data
    val herbStory = remember {
        HerbStoryData(
            id = herbId,
            name = "Ashwagandha",
            scientificName = "Withania somnifera",
            description = "A powerful adaptogenic herb known for its stress-relieving and energy-boosting properties.",
            qualityGrade = "Premium",
            harvestDate = "2024-01-15",
            location = "Organic Farm, Uttarakhand, India",
            farmer = "Rajesh Kumar",
            cooperative = "Himalayan Herbs Cooperative",
            photos = listOf(
                "https://example.com/ashwagandha1.jpg",
                "https://example.com/ashwagandha2.jpg",
                "https://example.com/ashwagandha3.jpg"
            ),
            journey = listOf(
                JourneyStep(
                    date = "2024-01-15",
                    location = "Organic Farm, Uttarakhand",
                    action = "Harvested",
                    description = "Fresh roots harvested from 3-year-old plants",
                    temperature = "22°C",
                    humidity = "65%"
                ),
                JourneyStep(
                    date = "2024-01-16",
                    location = "Processing Unit, Dehradun",
                    action = "Cleaned & Dried",
                    description = "Roots cleaned and sun-dried for 3 days",
                    temperature = "28°C",
                    humidity = "45%"
                ),
                JourneyStep(
                    date = "2024-01-20",
                    location = "Quality Lab, Delhi",
                    action = "Tested",
                    description = "Quality tested for purity and potency",
                    temperature = "25°C",
                    humidity = "50%"
                ),
                JourneyStep(
                    date = "2024-01-22",
                    location = "Packaging Unit, Mumbai",
                    action = "Packaged",
                    description = "Packaged in eco-friendly containers",
                    temperature = "24°C",
                    humidity = "55%"
                ),
                JourneyStep(
                    date = "2024-01-25",
                    location = "Distribution Center, Bangalore",
                    action = "Shipped",
                    description = "Shipped to retail stores",
                    temperature = "26°C",
                    humidity = "60%"
                )
            ),
            blockchainHash = "0x1234567890abcdef1234567890abcdef12345678",
            certifications = listOf(
                "Organic Certified",
                "ISO 22000",
                "GMP Certified",
                "Fair Trade"
            )
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        AyurGreen.copy(alpha = 0.1f),
                        AyurBeige.copy(alpha = 0.3f)
                    )
                )
            )
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header
            item {
                AnimatedVisibility(
                    visible = showContent,
                    enter = slideInVertically(
                        initialOffsetY = { -it },
                        animationSpec = tween(800, easing = EaseOutCubic)
                    ) + fadeIn(animationSpec = tween(800))
                ) {
                    HerbStoryHeader(
                        herbStory = herbStory,
                        onBackClick = { navController.popBackStack() }
                    )
                }
            }
            
            // Photos Section
            item {
                AnimatedVisibility(
                    visible = showContent,
                    enter = slideInVertically(
                        initialOffsetY = { it },
                        animationSpec = tween(800, delayMillis = 200, easing = EaseOutCubic)
                    ) + fadeIn(animationSpec = tween(800, delayMillis = 200))
                ) {
                    HerbPhotosSection(herbStory = herbStory)
                }
            }
            
            // Journey Timeline
            item {
                AnimatedVisibility(
                    visible = showContent,
                    enter = slideInVertically(
                        initialOffsetY = { it },
                        animationSpec = tween(800, delayMillis = 400, easing = EaseOutCubic)
                    ) + fadeIn(animationSpec = tween(800, delayMillis = 400))
                ) {
                    JourneyTimelineSection(herbStory = herbStory)
                }
            }
            
            // Certifications
            item {
                AnimatedVisibility(
                    visible = showContent,
                    enter = slideInVertically(
                        initialOffsetY = { it },
                        animationSpec = tween(800, delayMillis = 600, easing = EaseOutCubic)
                    ) + fadeIn(animationSpec = tween(800, delayMillis = 600))
                ) {
                    CertificationsSection(herbStory = herbStory)
                }
            }
            
            // Blockchain Info
            item {
                AnimatedVisibility(
                    visible = showContent,
                    enter = slideInVertically(
                        initialOffsetY = { it },
                        animationSpec = tween(800, delayMillis = 800, easing = EaseOutCubic)
                    ) + fadeIn(animationSpec = tween(800, delayMillis = 800))
                ) {
                    BlockchainSection(herbStory = herbStory)
                }
            }
            
            // Bottom Spacing
            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun HerbStoryHeader(
    herbStory: HerbStoryData,
    onBackClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .shadow(8.dp, RoundedCornerShape(20.dp)),
        colors = CardDefaults.cardColors(containerColor = White),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp)
        ) {
            // Back Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBackClick
                ) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = AyurCharcoal
                    )
                }
                
                Text(
                    text = "Herb Story",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AyurCharcoal
                )
                
                Spacer(modifier = Modifier.width(48.dp))
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Herb Info
            Text(
                text = herbStory.name,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = AyurGreen
            )
            
            Text(
                text = herbStory.scientificName,
                fontSize = 16.sp,
                color = AyurCharcoal.copy(alpha = 0.7f),
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = herbStory.description,
                fontSize = 14.sp,
                color = AyurCharcoal,
                lineHeight = 20.sp
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Key Info Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                InfoChip(
                    icon = Icons.Filled.Star,
                    label = "Quality",
                    value = herbStory.qualityGrade,
                    color = AyurOrange
                )
                
                InfoChip(
                    icon = Icons.Filled.CalendarToday,
                    label = "Harvested",
                    value = herbStory.harvestDate,
                    color = AyurGreen
                )
                
                InfoChip(
                    icon = Icons.Filled.LocationOn,
                    label = "Location",
                    value = "Uttarakhand",
                    color = AyurCharcoal
                )
            }
        }
    }
}

@Composable
fun InfoChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    color: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            modifier = Modifier.size(20.dp),
            tint = color
        )
        
        Spacer(modifier = Modifier.height(4.dp))
        
        Text(
            text = label,
            fontSize = 12.sp,
            color = AyurCharcoal.copy(alpha = 0.7f)
        )
        
        Text(
            text = value,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )
    }
}

@Composable
fun HerbPhotosSection(herbStory: HerbStoryData) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .shadow(4.dp, RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = White),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "Photos",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = AyurCharcoal
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(herbStory.photos) { photo ->
                    PhotoCard(photoUrl = photo)
                }
            }
        }
    }
}

@Composable
fun PhotoCard(photoUrl: String) {
    Card(
        modifier = Modifier
            .size(120.dp)
            .shadow(2.dp, RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = AyurBeige),
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.Image,
                contentDescription = "Herb Photo",
                modifier = Modifier.size(40.dp),
                tint = AyurGreen
            )
        }
    }
}

@Composable
fun JourneyTimelineSection(herbStory: HerbStoryData) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .shadow(4.dp, RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = White),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "Journey Timeline",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = AyurCharcoal
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            herbStory.journey.forEachIndexed { index, step ->
                JourneyStepItem(
                    step = step,
                    isLast = index == herbStory.journey.size - 1
                )
                
                if (index < herbStory.journey.size - 1) {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun JourneyStepItem(
    step: JourneyStep,
    isLast: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Timeline indicator
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier.size(12.dp),
                colors = CardDefaults.cardColors(containerColor = AyurGreen),
                shape = CircleShape
            ) {}
            
            if (!isLast) {
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(60.dp)
                        .background(
                            AyurGreen.copy(alpha = 0.3f),
                            RoundedCornerShape(1.dp)
                        )
                )
            }
        }
        
        Spacer(modifier = Modifier.width(16.dp))
        
        // Step content
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = step.action,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = AyurGreen
            )
            
            Text(
                text = step.date,
                fontSize = 12.sp,
                color = AyurCharcoal.copy(alpha = 0.7f)
            )
            
            Text(
                text = step.location,
                fontSize = 14.sp,
                color = AyurCharcoal,
                fontWeight = FontWeight.Medium
            )
            
            Text(
                text = step.description,
                fontSize = 13.sp,
                color = AyurCharcoal.copy(alpha = 0.8f),
                lineHeight = 18.sp
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.Thermostat,
                    contentDescription = "Temperature",
                    modifier = Modifier.size(16.dp),
                    tint = AyurOrange
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = step.temperature,
                    fontSize = 12.sp,
                    color = AyurCharcoal.copy(alpha = 0.7f)
                )
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Icon(
                    imageVector = Icons.Filled.WaterDrop,
                    contentDescription = "Humidity",
                    modifier = Modifier.size(16.dp),
                    tint = AyurGreen
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = step.humidity,
                    fontSize = 12.sp,
                    color = AyurCharcoal.copy(alpha = 0.7f)
                )
            }
        }
    }
}

@Composable
fun CertificationsSection(herbStory: HerbStoryData) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .shadow(4.dp, RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = White),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "Certifications",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = AyurCharcoal
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            herbStory.certifications.forEach { certification ->
                CertificationItem(certification = certification)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun CertificationItem(certification: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Filled.Verified,
            contentDescription = "Certified",
            modifier = Modifier.size(20.dp),
            tint = StatusGreen
        )
        
        Spacer(modifier = Modifier.width(12.dp))
        
        Text(
            text = certification,
            fontSize = 14.sp,
            color = AyurCharcoal,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun BlockchainSection(herbStory: HerbStoryData) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .shadow(4.dp, RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = White),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.Security,
                    contentDescription = "Blockchain",
                    modifier = Modifier.size(24.dp),
                    tint = AyurGreen
                )
                
                Spacer(modifier = Modifier.width(8.dp))
                
                Text(
                    text = "Blockchain Verified",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AyurCharcoal
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = "Transaction Hash:",
                fontSize = 12.sp,
                color = AyurCharcoal.copy(alpha = 0.7f)
            )
            
            Text(
                text = herbStory.blockchainHash,
                fontSize = 12.sp,
                color = AyurGreen,
                fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "This herb's journey has been recorded on the blockchain, ensuring complete transparency and authenticity.",
                fontSize = 13.sp,
                color = AyurCharcoal.copy(alpha = 0.8f),
                lineHeight = 18.sp
            )
        }
    }
}

// Data classes
data class HerbStoryData(
    val id: String,
    val name: String,
    val scientificName: String,
    val description: String,
    val qualityGrade: String,
    val harvestDate: String,
    val location: String,
    val farmer: String,
    val cooperative: String,
    val photos: List<String>,
    val journey: List<JourneyStep>,
    val blockchainHash: String,
    val certifications: List<String>
)

data class JourneyStep(
    val date: String,
    val location: String,
    val action: String,
    val description: String,
    val temperature: String,
    val humidity: String
)
