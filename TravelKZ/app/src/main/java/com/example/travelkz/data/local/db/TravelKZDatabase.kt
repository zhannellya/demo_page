package com.example.travelkz.data.local.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        UserEntity::class,
        FavoriteEntity::class,
        BookingEntity::class,
        BookingParticipantEntity::class,
        ChatEntity::class,
        MessageEntity::class,
        ReviewEntity::class,
        NotificationEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class TravelKZDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun favoriteDao(): FavoriteDao
    abstract fun bookingDao(): BookingDao
    abstract fun participantDao(): BookingParticipantDao
    abstract fun chatDao(): ChatDao
    abstract fun messageDao(): MessageDao
    abstract fun reviewDao(): ReviewDao
    abstract fun notificationDao(): NotificationDao

    companion object {
        fun create(context: Context): TravelKZDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                TravelKZDatabase::class.java,
                "travelkz.db"
            ).fallbackToDestructiveMigration().build()
        }
    }
}
