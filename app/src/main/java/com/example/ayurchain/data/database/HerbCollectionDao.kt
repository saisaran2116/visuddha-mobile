package com.example.ayurchain.data.database

import androidx.room.*
import com.example.ayurchain.data.model.HerbCollection
import com.example.ayurchain.data.model.SyncStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface HerbCollectionDao {
    @Query("SELECT * FROM herb_collections ORDER BY createdAt DESC")
    fun getAllCollections(): Flow<List<HerbCollection>>
    
    @Query("SELECT * FROM herb_collections WHERE syncStatus = :status ORDER BY createdAt DESC")
    fun getCollectionsByStatus(status: SyncStatus): Flow<List<HerbCollection>>
    
    @Query("SELECT * FROM herb_collections WHERE syncStatus = 'PENDING' ORDER BY createdAt DESC")
    fun getPendingCollections(): Flow<List<HerbCollection>>
    
    @Query("SELECT * FROM herb_collections WHERE id = :id")
    suspend fun getCollectionById(id: String): HerbCollection?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCollection(collection: HerbCollection)
    
    @Update
    suspend fun updateCollection(collection: HerbCollection)
    
    @Delete
    suspend fun deleteCollection(collection: HerbCollection)
    
    @Query("DELETE FROM herb_collections WHERE id = :id")
    suspend fun deleteCollectionById(id: String)
}