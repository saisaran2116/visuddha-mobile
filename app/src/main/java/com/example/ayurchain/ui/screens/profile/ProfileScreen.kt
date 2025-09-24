package com.example.ayurchain.ui.screens.profile

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ayurchain.R
import com.example.ayurchain.navigation.Screen
import com.example.ayurchain.ui.theme.*
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    navController: androidx.navigation.NavController
) {
    var showEditProfile by remember { mutableStateOf(false) }
    var showLanguageSettings by remember { mutableStateOf(false) }
    var showSyncSettings by remember { mutableStateOf(false) }
    var showHelp by remember { mutableStateOf(false) }
    var showAbout by remember { mutableStateOf(false) }
    var showLogoutDialog by remember { mutableStateOf(false) }
    var showWelcome by remember { mutableStateOf(false) }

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
                        text = "Profile & Settings",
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
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Profile header
            item {
                AnimatedVisibility(
                    visible = showWelcome,
                    enter = scaleIn() + fadeIn()
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(8.dp, RoundedCornerShape(20.dp)),
                        colors = CardDefaults.cardColors(containerColor = White),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Profile picture
                            Box(
                                modifier = Modifier
                                    .size(100.dp)
                                    .shadow(8.dp, CircleShape)
                                    .background(
                                        brush = Brush.radialGradient(
                                            colors = listOf(AyurGreen, AyurGreenLight)
                                        ),
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = "Profile",
                                    tint = Color.White,
                                    modifier = Modifier.size(50.dp)
                                )
                            }
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            Text(
                                text = "Rajesh Kumar",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = AyurGreen
                            )
                            
                            Text(
                                text = "Farmer",
                                fontSize = 16.sp,
                                color = AyurCharcoal
                            )
                            
                            Text(
                                text = "rajesh.kumar@example.com",
                                fontSize = 14.sp,
                                color = AyurCharcoal.copy(alpha = 0.7f)
                            )
                            
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            Text(
                                text = "Aadhaar: 1234****5678",
                                fontSize = 12.sp,
                                color = AyurCharcoal.copy(alpha = 0.7f)
                            )
                        }
                    }
                }
            }

            // Quick stats
            item {
                AnimatedVisibility(
                    visible = showWelcome,
                    enter = slideInVertically() + fadeIn()
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(4.dp, RoundedCornerShape(16.dp)),
                        colors = CardDefaults.cardColors(containerColor = White),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            StatItem(
                                title = "Collections",
                                value = "24",
                                color = AyurGreen
                            )
                            StatItem(
                                title = "Synced",
                                value = "21",
                                color = StatusGreen
                            )
                            StatItem(
                                title = "Pending",
                                value = "3",
                                color = StatusOrange
                            )
                        }
                    }
                }
            }

            // Settings sections
            item {
                AnimatedVisibility(
                    visible = showWelcome,
                    enter = slideInVertically() + fadeIn()
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Account Settings",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = AyurCharcoal,
                            modifier = Modifier.padding(horizontal = 4.dp)
                        )
                        
                        ModernProfileItem(
                            title = "Edit Profile",
                            subtitle = "Update your personal information",
                            icon = Icons.Default.Person,
                            onClick = { showEditProfile = true }
                        )
                        
                        ModernProfileItem(
                            title = "Change Password",
                            subtitle = "Update your account password",
                            icon = Icons.Default.Lock,
                            onClick = { /* TODO: Navigate to change password */ }
                        )
                        
                        ModernProfileItem(
                            title = "Language Settings",
                            subtitle = "English, हिंदी",
                            icon = Icons.Default.Language,
                            onClick = { showLanguageSettings = true }
                        )
                    }
                }
            }

            item {
                AnimatedVisibility(
                    visible = showWelcome,
                    enter = slideInVertically() + fadeIn()
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "App Settings",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = AyurCharcoal,
                            modifier = Modifier.padding(horizontal = 4.dp)
                        )
                        
                        ModernProfileItem(
                            title = "Sync Settings",
                            subtitle = "Configure data synchronization",
                            icon = Icons.Default.Sync,
                            onClick = { showSyncSettings = true }
                        )
                        
                        ModernProfileItem(
                            title = "Notifications",
                            subtitle = "Manage notification preferences",
                            icon = Icons.Default.Notifications,
                            onClick = { /* TODO: Navigate to notifications */ }
                        )
                        
                        ModernProfileItem(
                            title = "Privacy & Security",
                            subtitle = "Data protection and security settings",
                            icon = Icons.Default.Security,
                            onClick = { /* TODO: Navigate to privacy */ }
                        )
                    }
                }
            }

            item {
                AnimatedVisibility(
                    visible = showWelcome,
                    enter = slideInVertically() + fadeIn()
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Support & Info",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = AyurCharcoal,
                            modifier = Modifier.padding(horizontal = 4.dp)
                        )
                        
                        ModernProfileItem(
                            title = "Help & Support",
                            subtitle = "Get help and contact support",
                            icon = Icons.Default.Help,
                            onClick = { showHelp = true }
                        )
                        
                        ModernProfileItem(
                            title = "About Viśuddha",
                            subtitle = "App version and information",
                            icon = Icons.Default.Info,
                            onClick = { showAbout = true }
                        )
                        
                        ModernProfileItem(
                            title = "Privacy Policy",
                            subtitle = "Read our privacy policy",
                            icon = Icons.Default.Policy,
                            onClick = { /* TODO: Navigate to privacy policy */ }
                        )
                    }
                }
            }

            item {
                AnimatedVisibility(
                    visible = showWelcome,
                    enter = slideInVertically() + fadeIn()
                ) {
                    ModernProfileItem(
                        title = "Logout",
                        subtitle = "Sign out of your account",
                        icon = Icons.Default.ExitToApp,
                        isDestructive = true,
                        onClick = { showLogoutDialog = true }
                    )
                }
            }
        }
    }

    // Dialogs
    if (showEditProfile) {
        EditProfileDialog(
            onDismiss = { showEditProfile = false },
            onSave = { /* TODO: Save profile changes */ }
        )
    }

    if (showLanguageSettings) {
        LanguageSettingsDialog(
            onDismiss = { showLanguageSettings = false },
            onLanguageSelected = { /* TODO: Change language */ }
        )
    }

    if (showSyncSettings) {
        SyncSettingsDialog(
            onDismiss = { showSyncSettings = false },
            onSettingsChanged = { /* TODO: Update sync settings */ }
        )
    }

    if (showHelp) {
        HelpDialog(
            onDismiss = { showHelp = false }
        )
    }

    if (showAbout) {
        AboutDialog(
            onDismiss = { showAbout = false }
        )
    }

    if (showLogoutDialog) {
        LogoutDialog(
            onDismiss = { showLogoutDialog = false },
            onLogout = {
                // TODO: Handle logout
                navController.navigate(Screen.Login.route) {
                    popUpTo(Screen.Dashboard.route) { inclusive = true }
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
fun ModernProfileItem(
    title: String,
    subtitle: String,
    icon: ImageVector,
    isDestructive: Boolean = false,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(2.dp, RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = White),
        shape = RoundedCornerShape(12.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        color = if (isDestructive) StatusRed.copy(alpha = 0.1f) else AyurGreen.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = if (isDestructive) StatusRed else AyurGreen,
                    modifier = Modifier.size(24.dp)
                )
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (isDestructive) StatusRed else AyurCharcoal
                )
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = AyurCharcoal.copy(alpha = 0.7f)
                )
            }
            
            Icon(
                imageVector = Icons.Default.KeyboardArrowRight,
                contentDescription = "Navigate",
                tint = AyurCharcoal.copy(alpha = 0.5f),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun EditProfileDialog(
    onDismiss: () -> Unit,
    onSave: () -> Unit
) {
    var name by remember { mutableStateOf("Rajesh Kumar") }
    var email by remember { mutableStateOf("rajesh.kumar@example.com") }
    var cooperativeName by remember { mutableStateOf("Green Valley Cooperative") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Edit Profile",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = AyurGreen
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Full Name") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = AyurGreen,
                        focusedLabelColor = AyurGreen,
                        cursorColor = AyurGreen
                    ),
                    shape = RoundedCornerShape(8.dp)
                )
                
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = AyurGreen,
                        focusedLabelColor = AyurGreen,
                        cursorColor = AyurGreen
                    ),
                    shape = RoundedCornerShape(8.dp)
                )
                
                OutlinedTextField(
                    value = cooperativeName,
                    onValueChange = { cooperativeName = it },
                    label = { Text("Cooperative Name") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = AyurGreen,
                        focusedLabelColor = AyurGreen,
                        cursorColor = AyurGreen
                    ),
                    shape = RoundedCornerShape(8.dp)
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onSave()
                    onDismiss()
                },
                colors = ButtonDefaults.buttonColors(containerColor = AyurGreen)
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = AyurCharcoal)
            }
        }
    )
}

@Composable
fun LanguageSettingsDialog(
    onDismiss: () -> Unit,
    onLanguageSelected: (String) -> Unit
) {
    var selectedLanguage by remember { mutableStateOf("English") }
    val languages = listOf("English", "हिंदी")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Language Settings",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = AyurGreen
            )
        },
        text = {
            Column {
                languages.forEach { language ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = selectedLanguage == language,
                            onClick = { selectedLanguage = language },
                            colors = RadioButtonDefaults.colors(
                                selectedColor = AyurGreen
                            )
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = language,
                            fontSize = 16.sp,
                            color = AyurCharcoal
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onLanguageSelected(selectedLanguage)
                    onDismiss()
                },
                colors = ButtonDefaults.buttonColors(containerColor = AyurGreen)
            ) {
                Text("Apply")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = AyurCharcoal)
            }
        }
    )
}

@Composable
fun SyncSettingsDialog(
    onDismiss: () -> Unit,
    onSettingsChanged: () -> Unit
) {
    var autoSync by remember { mutableStateOf(true) }
    var syncOnWifiOnly by remember { mutableStateOf(false) }
    var syncInterval by remember { mutableStateOf("15 minutes") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Sync Settings",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = AyurGreen
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Auto Sync",
                        fontSize = 16.sp,
                        color = AyurCharcoal
                    )
                    Switch(
                        checked = autoSync,
                        onCheckedChange = { autoSync = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = AyurGreen
                        )
                    )
                }
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "WiFi Only",
                        fontSize = 16.sp,
                        color = AyurCharcoal
                    )
                    Switch(
                        checked = syncOnWifiOnly,
                        onCheckedChange = { syncOnWifiOnly = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = AyurGreen
                        )
                    )
                }
                
                Text(
                    text = "Sync Interval: $syncInterval",
                    fontSize = 14.sp,
                    color = AyurCharcoal.copy(alpha = 0.7f)
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onSettingsChanged()
                    onDismiss()
                },
                colors = ButtonDefaults.buttonColors(containerColor = AyurGreen)
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = AyurCharcoal)
            }
        }
    )
}

@Composable
fun HelpDialog(
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Help & Support",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = AyurGreen
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Need help? We're here for you!",
                    fontSize = 16.sp,
                    color = AyurCharcoal
                )
                Text(
                    text = "📧 Email: support@visuddha.com",
                    fontSize = 14.sp,
                    color = AyurCharcoal
                )
                Text(
                    text = "📞 Phone: +91 98765 43210",
                    fontSize = 14.sp,
                    color = AyurCharcoal
                )
                Text(
                    text = "💬 WhatsApp: +91 98765 43210",
                    fontSize = 14.sp,
                    color = AyurCharcoal
                )
                Text(
                    text = "🌐 Website: www.visuddha.com",
                    fontSize = 14.sp,
                    color = AyurCharcoal
                )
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

@Composable
fun AboutDialog(
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "About Viśuddha",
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
                    text = "Viśuddha v1.0.0",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = AyurCharcoal
                )
                Text(
                    text = "Empowering farmers with blockchain technology for transparent herb collection tracking.",
                    fontSize = 14.sp,
                    color = AyurCharcoal
                )
                Text(
                    text = "Built with ❤️ for the farming community",
                    fontSize = 14.sp,
                    color = AyurCharcoal
                )
                Text(
                    text = "© 2024 Viśuddha. All rights reserved.",
                    fontSize = 12.sp,
                    color = AyurCharcoal.copy(alpha = 0.7f)
                )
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

@Composable
fun LogoutDialog(
    onDismiss: () -> Unit,
    onLogout: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Logout",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = AyurGreen
            )
        },
        text = {
            Text(
                text = "Are you sure you want to logout? You'll need to sign in again to access your data.",
                fontSize = 14.sp,
                color = AyurCharcoal
            )
        },
        confirmButton = {
            Button(
                onClick = {
                    onLogout()
                    onDismiss()
                },
                colors = ButtonDefaults.buttonColors(containerColor = StatusRed)
            ) {
                Text("Logout")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = AyurCharcoal)
            }
        }
    )
}
