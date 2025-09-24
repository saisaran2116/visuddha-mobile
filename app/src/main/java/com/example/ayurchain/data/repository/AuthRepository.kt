package com.example.ayurchain.data.repository

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.example.ayurchain.data.database.UserDao
import com.example.ayurchain.data.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import java.util.concurrent.TimeUnit
class AuthRepository(
    private val userDao: UserDao,
    private val context: Context
) {
    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val sharedPreferences = EncryptedSharedPreferences.create(
        context,
        "auth_prefs",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    suspend fun login(emailOrAadhaar: String, password: String): Result<AuthResponse> {
        return try {
            // TODO: Implement actual API call
            // For now, simulate login
            val user = userDao.getUserByEmail(emailOrAadhaar)
            if (user != null) {
                // Simulate password check
                if (password == "password123") {
                    val token = generateJwtToken(user.id)
                    saveAuthToken(user.id, token, "refresh_token", System.currentTimeMillis() + TimeUnit.HOURS.toMillis(24))
                    Result.success(AuthResponse(true, "Login successful", token, user))
                } else {
                    Result.failure(Exception("Invalid password"))
                }
            } else {
                Result.failure(Exception("User not found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun register(request: RegisterRequest): Result<AuthResponse> {
        return try {
            // TODO: Implement actual API call
            // For now, simulate registration
            val user = User(
                id = generateUserId(),
                name = request.name,
                email = request.email,
                role = request.role,
                aadhaarNumber = request.aadhaarNumber
            )
            userDao.insertUser(user)
            val token = generateJwtToken(user.id)
            saveAuthToken(user.id, token, "refresh_token", System.currentTimeMillis() + TimeUnit.HOURS.toMillis(24))
            Result.success(AuthResponse(true, "Registration successful", token, user))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun sendAadhaarOtp(aadhaarNumber: String): Result<OtpResponse> {
        return try {
            // TODO: Implement actual OTP service
            // For now, simulate OTP sending
            Result.success(OtpResponse(true, "OTP sent successfully", true))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun verifyAadhaarOtp(aadhaarNumber: String, otp: String): Result<OtpResponse> {
        return try {
            // TODO: Implement actual OTP verification
            // For now, simulate OTP verification (accept "123456")
            if (otp == "123456") {
                Result.success(OtpResponse(true, "OTP verified successfully"))
            } else {
                Result.failure(Exception("Invalid OTP"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun forgotPassword(email: String): Result<AuthResponse> {
        return try {
            // TODO: Implement actual forgot password API
            Result.success(AuthResponse(true, "Password reset link sent to your email"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun resetPassword(token: String, newPassword: String): Result<AuthResponse> {
        return try {
            // TODO: Implement actual password reset API
            Result.success(AuthResponse(true, "Password reset successful"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun logout() {
        clearAuthToken()
    }

    fun getCurrentUser(): Flow<User?> {
        return userDao.getUserByIdFlow(getCurrentUserId() ?: "")
    }

    fun isLoggedIn(): Boolean {
        val token = getAuthToken()
        val expiresAt = getTokenExpiry()
        return token != null && expiresAt > System.currentTimeMillis()
    }

    private fun saveAuthToken(userId: String, accessToken: String, refreshToken: String, expiresAt: Long) {
        sharedPreferences.edit()
            .putString("user_id", userId)
            .putString("access_token", accessToken)
            .putString("refresh_token", refreshToken)
            .putLong("expires_at", expiresAt)
            .apply()
    }

    private fun getAuthToken(): String? {
        return sharedPreferences.getString("access_token", null)
    }

    private fun getCurrentUserId(): String? {
        return sharedPreferences.getString("user_id", null)
    }

    private fun getTokenExpiry(): Long {
        return sharedPreferences.getLong("expires_at", 0)
    }

    private fun clearAuthToken() {
        sharedPreferences.edit().clear().apply()
    }

    private fun generateJwtToken(userId: String): String {
        // TODO: Implement actual JWT generation
        return "jwt_token_$userId"
    }

    private fun generateUserId(): String {
        return "user_${System.currentTimeMillis()}"
    }
}
