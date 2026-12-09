package com.example.rebuildkz.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.rebuildkz.data.dao.AdminLogDao
import com.example.rebuildkz.data.dao.CategoryDao
import com.example.rebuildkz.data.dao.ChatDao
import com.example.rebuildkz.data.dao.CityDao
import com.example.rebuildkz.data.dao.ComplaintDao
import com.example.rebuildkz.data.dao.FavoriteDao
import com.example.rebuildkz.data.dao.MaterialDao
import com.example.rebuildkz.data.dao.MessageDao
import com.example.rebuildkz.data.dao.UserDao
import com.example.rebuildkz.data.entity.AdminLogEntity
import com.example.rebuildkz.data.entity.CategoryEntity
import com.example.rebuildkz.data.entity.ChatEntity
import com.example.rebuildkz.data.entity.CityEntity
import com.example.rebuildkz.data.entity.ComplaintEntity
import com.example.rebuildkz.data.entity.FavoriteEntity
import com.example.rebuildkz.data.entity.MaterialEntity
import com.example.rebuildkz.data.entity.MessageEntity
import com.example.rebuildkz.data.entity.UserEntity
import com.example.rebuildkz.util.Constants

@Database(
    entities = [
        UserEntity::class,
        CategoryEntity::class,
        CityEntity::class,
        MaterialEntity::class,
        FavoriteEntity::class,
        ChatEntity::class,
        MessageEntity::class,
        ComplaintEntity::class,
        AdminLogEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun categoryDao(): CategoryDao
    abstract fun cityDao(): CityDao
    abstract fun materialDao(): MaterialDao
    abstract fun favoriteDao(): FavoriteDao
    abstract fun chatDao(): ChatDao
    abstract fun messageDao(): MessageDao
    abstract fun complaintDao(): ComplaintDao
    abstract fun adminLogDao(): AdminLogDao

    companion object {
        @Volatile
        private var instance: AppDatabase? = null

        fun get(context: Context): AppDatabase =
            instance ?: synchronized(this) {
                instance ?: build(context.applicationContext).also { instance = it }
            }

        private fun build(context: Context): AppDatabase =
            Room.databaseBuilder(context, AppDatabase::class.java, Constants.DATABASE_NAME)
                .fallbackToDestructiveMigration()
                .build()
    }
}
