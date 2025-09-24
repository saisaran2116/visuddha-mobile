package com.example.ayurchain.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "herb_collections")
data class HerbCollection(
    @PrimaryKey
    val id: String,
    val userId: String,
    val herbSpecies: String,
    val latitude: Double,
    val longitude: Double,
    val locationName: String? = null,
    val moisturePercentage: Double? = null,
    val quantity: Double? = null,
    val qualityGrade: QualityGrade? = null,
    val notes: String? = null,
    val photos: List<String> = emptyList(),
    val syncStatus: SyncStatus = SyncStatus.PENDING,
    val blockchainHash: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

enum class QualityGrade {
    EXCELLENT,
    GOOD,
    FAIR,
    POOR
}

enum class SyncStatus {
    PENDING,
    SYNCING,
    SYNCED,
    ERROR
}