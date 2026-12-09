package com.example.travelkz.data.local.db

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query

@Entity(tableName = "custom_tours")
data class CustomTourEntity(
    @PrimaryKey val id: String,
    val json: String
)

@Dao
interface CustomTourDao {
    @Query("SELECT * FROM custom_tours")
    fun allSync(): List<CustomTourEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: CustomTourEntity)
}
