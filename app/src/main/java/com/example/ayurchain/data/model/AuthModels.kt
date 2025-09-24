package com.example.ayurchain.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "auth_tokens")
data class AuthToken(
    @PrimaryKey
    val userId: String,
    val accessToken: String,
    val refreshToken: String,
    val expiresAt: Long,
    val createdAt: Long = System.currentTimeMillis()
)

data class LoginRequest(
    val emailOrAadhaar: String,
    val password: String
)

data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String,
    val aadhaarNumber: String,
    val role: UserRole
)

data class AadhaarOtpRequest(
    val aadhaarNumber: String
)

data class VerifyOtpRequest(
    val aadhaarNumber: String,
    val otp: String
)

data class AuthResponse(
    val success: Boolean,
    val message: String,
    val token: String? = null,
    val user: User? = null
)

data class OtpResponse(
    val success: Boolean,
    val message: String,
    val otpSent: Boolean = false
)

data class ForgotPasswordRequest(
    val email: String
)

data class ResetPasswordRequest(
    val token: String,
    val newPassword: String
)
