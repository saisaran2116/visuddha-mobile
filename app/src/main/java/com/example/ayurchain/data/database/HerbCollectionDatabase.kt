package com.example.ayurchain.data.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context
import com.example.ayurchain.data.model.HerbCollection
import com.example.ayurchain.data.model.User

@Database(
    entities = [User::class, HerbCollection::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class HerbCollectionDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun herbCollectionDao(): HerbCollectionDao
    
    companion object {
        @Volatile
        private var INSTANCE: HerbCollectionDatabase? = null
        
        fun getDatabase(context: Context): HerbCollectionDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    HerbCollectionDatabase::class.java,
                    "herb_collection_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
