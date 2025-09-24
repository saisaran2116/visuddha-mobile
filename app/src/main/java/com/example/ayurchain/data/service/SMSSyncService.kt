package com.example.ayurchain.data.service

import android.content.Context
import android.telephony.SmsManager
import android.util.Log
import com.example.ayurchain.data.model.HerbCollection
import com.example.ayurchain.data.model.SyncStatus
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.*

class SMSSyncService(private val context: Context) {
    
    companion object {
        private const val TAG = "SMSSyncService"
        private const val SYNC_SERVER_PHONE = "+1234567890" // Replace with actual server number
        private const val MAX_SMS_LENGTH = 160
        private const val SMS_PREFIX = "AYURCHAIN"
    }
    
    /**
     * Send herb collection data via SMS for offline synchronization
     * This is optimized for low-bandwidth rural environments
     */
    suspend fun sendCollectionViaSMS(collection: HerbCollection): Result<String> = withContext(Dispatchers.IO) {
        try {
            val smsData = createSMSData(collection)
            val smsManager = SmsManager.getDefault()
            
            // Split long messages if needed
            val messages = smsManager.divideMessage(smsData)
            
            if (messages.size == 1) {
                // Single SMS
                smsManager.sendTextMessage(
                    SYNC_SERVER_PHONE,
                    null,
                    messages[0],
                    null,
                    null
                )
                Log.d(TAG, "SMS sent successfully for collection: ${collection.id}")
                Result.success("SMS sent successfully")
            } else {
                // Multiple SMS messages
                val sentParts = mutableListOf<String>()
                messages.forEachIndexed { index, message ->
                    val partNumber = index + 1
                    val totalParts = messages.size
                    val messageWithPart = "$SMS_PREFIX:$partNumber/$totalParts:$message"
                    
                    smsManager.sendTextMessage(
                        SYNC_SERVER_PHONE,
                        null,
                        messageWithPart,
                        null,
                        null
                    )
                    sentParts.add(messageWithPart)
                }
                Log.d(TAG, "Multiple SMS sent successfully for collection: ${collection.id}")
                Result.success("Multiple SMS sent successfully")
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to send SMS for collection: ${collection.id}", e)
            Result.failure(e)
        }
    }
    
    /**
     * Create compact SMS data format optimized for rural environments
     */
    private fun createSMSData(collection: HerbCollection): String {
        val dateFormat = SimpleDateFormat("yyyyMMddHHmm", Locale.getDefault())
        
        return try {
            val json = JSONObject().apply {
                put("id", collection.id)
                put("userId", collection.userId)
                put("species", collection.herbSpecies)
                put("lat", String.format("%.6f", collection.latitude))
                put("lng", String.format("%.6f", collection.longitude))
                put("location", collection.locationName ?: "")
                put("moisture", collection.moisturePercentage ?: 0.0)
                put("quantity", collection.quantity ?: 0.0)
                put("quality", collection.qualityGrade?.name ?: "GOOD")
                put("notes", collection.notes ?: "")
                put("photos", collection.photos.joinToString(","))
                put("timestamp", dateFormat.format(Date(collection.createdAt)))
                put("syncType", "SMS")
            }
            
            "$SMS_PREFIX:${json.toString()}"
        } catch (e: Exception) {
            Log.e(TAG, "Failed to create SMS data", e)
            // Fallback to simple format
            "$SMS_PREFIX:${collection.id}:${collection.herbSpecies}:${collection.latitude}:${collection.longitude}:${dateFormat.format(Date(collection.createdAt))}"
        }
    }
    
    /**
     * Parse incoming SMS response from server
     */
    fun parseSMSResponse(smsBody: String): SMSResponse? {
        return try {
            if (!smsBody.startsWith(SMS_PREFIX)) return null
            
            val parts = smsBody.split(":", limit = 3)
            if (parts.size < 3) return null
            
            val responseType = parts[1]
            val data = parts[2]
            
            when (responseType) {
                "ACK" -> {
                    val json = JSONObject(data)
                    SMSResponse(
                        type = SMSResponseType.ACKNOWLEDGMENT,
                        collectionId = json.getString("id"),
                        blockchainHash = json.optString("blockchainHash", null),
                        message = json.optString("message", "Data received successfully")
                    )
                }
                "ERROR" -> {
                    val json = JSONObject(data)
                    SMSResponse(
                        type = SMSResponseType.ERROR,
                        collectionId = json.getString("id"),
                        blockchainHash = null,
                        message = json.getString("error")
                    )
                }
                "SYNC" -> {
                    val json = JSONObject(data)
                    SMSResponse(
                        type = SMSResponseType.SYNC_REQUEST,
                        collectionId = json.getString("id"),
                        blockchainHash = null,
                        message = json.optString("message", "Sync request received")
                    )
                }
                else -> null
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to parse SMS response", e)
            null
        }
    }
    
    /**
     * Send bulk collections via SMS (for batch sync)
     */
    suspend fun sendBulkCollections(collections: List<HerbCollection>): Result<String> = withContext(Dispatchers.IO) {
        try {
            var successCount = 0
            var failureCount = 0
            
            collections.forEach { collection ->
            val result = sendCollectionViaSMS(collection)
            if (result.isSuccess) {
                successCount++
            } else {
                failureCount++
            }
                
                // Add delay between SMS to avoid overwhelming the network
                kotlinx.coroutines.delay(2000)
            }
            
            Result.success("Bulk SMS sent: $successCount success, $failureCount failed")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to send bulk SMS", e)
            Result.failure(e)
        }
    }
    
    /**
     * Check if SMS sync is available and preferred over internet
     */
    fun isSMSSyncPreferred(): Boolean {
        // In rural areas, SMS might be more reliable than internet
        // This could be based on network conditions, user preference, or location
        return true // For now, always prefer SMS in rural environments
    }
    
    /**
     * Get estimated cost for SMS sync
     */
    fun getEstimatedSMSCost(collection: HerbCollection): Int {
        val smsData = createSMSData(collection)
        val smsManager = SmsManager.getDefault()
        val messages = smsManager.divideMessage(smsData)
        return messages.size // Number of SMS messages needed
    }
}

data class SMSResponse(
    val type: SMSResponseType,
    val collectionId: String,
    val blockchainHash: String?,
    val message: String
)

enum class SMSResponseType {
    ACKNOWLEDGMENT,
    ERROR,
    SYNC_REQUEST
}
