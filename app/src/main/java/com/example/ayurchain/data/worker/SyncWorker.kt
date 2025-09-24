package com.example.ayurchain.data.worker

import android.content.Context
import androidx.work.*
import com.example.ayurchain.data.database.HerbCollectionDatabase
import com.example.ayurchain.data.model.SyncStatus
import com.example.ayurchain.data.service.NetworkConnectivityManager
import com.example.ayurchain.data.service.SMSSyncService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import java.util.concurrent.TimeUnit

class SyncWorker(
    context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    private val database = HerbCollectionDatabase.getDatabase(context)
    private val networkManager = NetworkConnectivityManager(context)
    private val smsSyncService = SMSSyncService(context)

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        try {
            // Get pending collections
            val pendingCollections = database.herbCollectionDao().getPendingCollections().first()
            
            // Get current network state
            val networkState = networkManager.getCurrentNetworkState()
            val syncMethod = networkManager.getRecommendedSyncMethod()
            
            var successCount = 0
            var failureCount = 0
            
            // Sync each pending collection
            pendingCollections.forEach { collection ->
                try {
                    // Update status to syncing
                    val updatedCollection = collection.copy(syncStatus = SyncStatus.SYNCING)
                    database.herbCollectionDao().updateCollection(updatedCollection)
                    
                    val syncResult = when (syncMethod) {
                        com.example.ayurchain.data.service.SyncMethod.SMS -> {
                            syncViaSMS(updatedCollection)
                        }
                        com.example.ayurchain.data.service.SyncMethod.INTERNET -> {
                            syncViaInternet(updatedCollection)
                        }
                        com.example.ayurchain.data.service.SyncMethod.HYBRID -> {
                            // Try internet first, fallback to SMS
                            val internetResult = syncViaInternet(updatedCollection)
                            if (internetResult.isFailure) {
                                syncViaSMS(updatedCollection)
                            } else {
                                internetResult
                            }
                        }
                    }
                    
                    if (syncResult.isSuccess) {
                        // Mark as synced
                        val syncedCollection = updatedCollection.copy(
                            syncStatus = SyncStatus.SYNCED,
                            blockchainHash = "blockchain_hash_${updatedCollection.id}"
                        )
                        database.herbCollectionDao().updateCollection(syncedCollection)
                        successCount++
                    } else {
                        // Mark as error
                        val errorCollection = updatedCollection.copy(syncStatus = SyncStatus.ERROR)
                        database.herbCollectionDao().updateCollection(errorCollection)
                        failureCount++
                    }
                    
                } catch (e: Exception) {
                    // Mark as error
                    val errorCollection = collection.copy(syncStatus = SyncStatus.ERROR)
                    database.herbCollectionDao().updateCollection(errorCollection)
                    failureCount++
                }
                
                // Add delay between syncs to avoid overwhelming the network
                kotlinx.coroutines.delay(2000)
            }
            
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
    
    private suspend fun syncViaSMS(collection: com.example.ayurchain.data.model.HerbCollection): kotlin.Result<Unit> {
        return try {
            val result = smsSyncService.sendCollectionViaSMS(collection)
            if (result.isSuccess) {
                kotlin.Result.success(Unit)
            } else {
                kotlin.Result.failure(result.exceptionOrNull() ?: Exception("SMS sync failed"))
            }
        } catch (e: Exception) {
            kotlin.Result.failure(e)
        }
    }
    
    private suspend fun syncViaInternet(collection: com.example.ayurchain.data.model.HerbCollection): kotlin.Result<Unit> {
        return try {
            // TODO: Implement actual internet sync with blockchain
            // For now, simulate internet sync
            kotlinx.coroutines.delay(1000)
            kotlin.Result.success(Unit)
        } catch (e: Exception) {
            kotlin.Result.failure(e)
        }
    }

    companion object {
        const val WORK_NAME = "sync_worker"
        
        fun enqueue(context: Context) {
            val constraints = Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .setRequiresBatteryNotLow(true)
                .build()

            val syncRequest = OneTimeWorkRequestBuilder<SyncWorker>()
                .setConstraints(constraints)
                .setBackoffCriteria(
                    BackoffPolicy.EXPONENTIAL,
                    1, TimeUnit.MINUTES
                )
                .build()

            WorkManager.getInstance(context)
                .enqueueUniqueWork(
                    WORK_NAME,
                    ExistingWorkPolicy.REPLACE,
                    syncRequest
                )
        }
    }
}
