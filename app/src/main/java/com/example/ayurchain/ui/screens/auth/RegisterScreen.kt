package com.example.ayurchain.ui.screens.auth

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.ArrowBack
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ayurchain.R
import com.example.ayurchain.data.model.UserRole
import com.example.ayurchain.navigation.Screen
import com.example.ayurchain.ui.theme.*
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    navController: androidx.navigation.NavController
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var aadhaarNumber by remember { mutableStateOf("") }
    var selectedRole by remember { mutableStateOf(UserRole.FARMER) }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }
    var showAadhaarOtp by remember { mutableStateOf(false) }
    var showWelcome by remember { mutableStateOf(false) }
    var expanded by remember { mutableStateOf(false) }

    // Animation triggers
    LaunchedEffect(Unit) {
        delay(300)
        showWelcome = true
    }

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
    ) {
        // Top App Bar with Back Button
        TopAppBar(
            title = {
                Text(
                    text = "Register",
                    color = AyurCharcoal,
                    fontWeight = FontWeight.Bold
                )
            },
            navigationIcon = {
                IconButton(
                    onClick = { 
                        android.util.Log.d("RegisterScreen", "Back button clicked!")
                        navController.popBackStack() 
                    }
                ) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = AyurCharcoal
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Transparent
            )
        )
        
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Animated Logo
            AnimatedVisibility(
                visible = showWelcome,
                enter = scaleIn() + fadeIn()
            ) {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .shadow(12.dp, RoundedCornerShape(50.dp))
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(AyurGreen, AyurGreenLight)
                            ),
                            shape = RoundedCornerShape(50.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🌿",
                        fontSize = 50.sp
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Welcome text with animation
            AnimatedVisibility(
                visible = showWelcome,
                enter = slideInVertically() + fadeIn()
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Join Viśuddha",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = AyurGreen,
                        textAlign = TextAlign.Center
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Text(
                        text = "Create your account to get started",
                        fontSize = 16.sp,
                        color = AyurCharcoal,
                        textAlign = TextAlign.Center
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Registration form with animation
            AnimatedVisibility(
                visible = showWelcome,
                enter = slideInVertically() + fadeIn()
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
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Name field
                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it },
                            label = { Text(stringResource(id = R.string.name)) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = "Name"
                                )
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = AyurGreen,
                                focusedLabelColor = AyurGreen,
                                cursorColor = AyurGreen
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                        
                        // Email field
                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            label = { Text(stringResource(id = R.string.email)) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Email,
                                    contentDescription = "Email"
                                )
                            },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = AyurGreen,
                                focusedLabelColor = AyurGreen,
                                cursorColor = AyurGreen
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                        
                        // Aadhaar field
                        OutlinedTextField(
                            value = aadhaarNumber,
                            onValueChange = { aadhaarNumber = it },
                            label = { Text("Aadhaar Number") },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = "Aadhaar"
                                )
                            },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = AyurGreen,
                                focusedLabelColor = AyurGreen,
                                cursorColor = AyurGreen
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                        
                        // Role dropdown
                        ExposedDropdownMenuBox(
                            expanded = expanded,
                            onExpandedChange = { expanded = !expanded }
                        ) {
                            OutlinedTextField(
                                value = when (selectedRole) {
                                    UserRole.FARMER -> stringResource(id = R.string.farmer)
                                    UserRole.COLLECTOR -> stringResource(id = R.string.collector)
                                },
                                onValueChange = {},
                                readOnly = true,
                                label = { Text(stringResource(id = R.string.role)) },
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
                                UserRole.values().forEach { role ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                when (role) {
                                                    UserRole.FARMER -> stringResource(id = R.string.farmer)
                                                    UserRole.COLLECTOR -> stringResource(id = R.string.collector)
                                                }
                                            )
                                        },
                                        onClick = {
                                            selectedRole = role
                                            expanded = false
                                        }
                                    )
                                }
                            }
                        }
                        
                        // Password field
                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            label = { Text(stringResource(id = R.string.password)) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = "Password"
                                )
                            },
                            trailingIcon = {
                                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                    Icon(
                                        imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                        contentDescription = if (passwordVisible) "Hide password" else "Show password"
                                    )
                                }
                            },
                            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = AyurGreen,
                                focusedLabelColor = AyurGreen,
                                cursorColor = AyurGreen
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                        
                        // Confirm Password field
                        OutlinedTextField(
                            value = confirmPassword,
                            onValueChange = { confirmPassword = it },
                            label = { Text("Confirm Password") },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = "Confirm Password"
                                )
                            },
                            trailingIcon = {
                                IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                                    Icon(
                                        imageVector = if (confirmPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                        contentDescription = if (confirmPasswordVisible) "Hide password" else "Show password"
                                    )
                                }
                            },
                            visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = AyurGreen,
                                focusedLabelColor = AyurGreen,
                                cursorColor = AyurGreen
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                        
                        // Error message
                        if (errorMessage.isNotEmpty()) {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = StatusRed.copy(alpha = 0.1f)),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = errorMessage,
                                    color = StatusRed,
                                    fontSize = 14.sp,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                        
                        // Register button
                        Button(
                            onClick = {
                                if (name.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty() && confirmPassword.isNotEmpty() && aadhaarNumber.isNotEmpty()) {
                                    if (password == confirmPassword) {
                                        if (aadhaarNumber.length == 12) {
                                            showAadhaarOtp = true
                                        } else {
                                            errorMessage = "Aadhaar number must be 12 digits"
                                        }
                                    } else {
                                        errorMessage = "Passwords do not match"
                                    }
                                } else {
                                    errorMessage = "Please fill in all fields"
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = AyurGreen
                            ),
                            shape = RoundedCornerShape(12.dp),
                            enabled = !isLoading
                        ) {
                            if (isLoading) {
                                CircularProgressIndicator(
                                    color = Color.White,
                                    modifier = Modifier.size(24.dp)
                                )
                            } else {
                                Text(
                                    text = stringResource(id = R.string.register),
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Login link
            AnimatedVisibility(
                visible = showWelcome,
                enter = slideInVertically() + fadeIn()
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Already have an account? ",
                        color = AyurCharcoal,
                        fontSize = 14.sp
                    )
                    TextButton(
                        onClick = { navController.navigate(Screen.Login.route) }
                    ) {
                        Text(
                            text = stringResource(id = R.string.login),
                            color = AyurGreen,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
    
    // Aadhaar OTP Dialog
    if (showAadhaarOtp) {
        AadhaarOtpDialog(
            aadhaarNumber = aadhaarNumber,
            onDismiss = { showAadhaarOtp = false },
            onOtpVerified = {
                // TODO: Complete registration
                navController.navigate(Screen.Dashboard.route)
            }
        )
    }
}

@Composable
fun AadhaarOtpDialog(
    aadhaarNumber: String,
    onDismiss: () -> Unit,
    onOtpVerified: () -> Unit
) {
    var otp by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }
    var otpSent by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Verify Aadhaar",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = AyurGreen
            )
        },
        text = {
            Column {
                Text(
                    text = "We've sent a 6-digit OTP to your registered mobile number linked with Aadhaar: ${aadhaarNumber.take(4)}****${aadhaarNumber.takeLast(4)}",
                    fontSize = 14.sp,
                    color = AyurCharcoal,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                
                if (!otpSent) {
                    Button(
                        onClick = {
                            // TODO: Send OTP
                            otpSent = true
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = AyurGreen),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Send OTP")
                    }
                } else {
                    OutlinedTextField(
                        value = otp,
                        onValueChange = { otp = it },
                        label = { Text("Enter OTP") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = AyurGreen,
                            focusedLabelColor = AyurGreen,
                            cursorColor = AyurGreen
                        ),
                        shape = RoundedCornerShape(8.dp)
                    )
                    
                    if (errorMessage.isNotEmpty()) {
                        Text(
                            text = errorMessage,
                            color = StatusRed,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }
            }
        },
        confirmButton = {
            if (otpSent) {
                Button(
                    onClick = {
                        if (otp.length == 6) {
                            isLoading = true
                            // TODO: Verify OTP
                            if (otp == "123456") {
                                onOtpVerified()
                            } else {
                                errorMessage = "Invalid OTP"
                                isLoading = false
                            }
                        } else {
                            errorMessage = "Please enter 6-digit OTP"
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = AyurGreen),
                    enabled = !isLoading && otp.length == 6
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            color = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    } else {
                        Text("Verify")
                    }
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = AyurCharcoal)
            }
        }
    )
}