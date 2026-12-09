package com.example.travelkz.data.local.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String,
    val fullName: String,
    val email: String,
    val phone: String,
    val passwordHash: String,
    val passwordSalt: String,
    val avatarUri: String,
    val birthDate: String,
    val city: String,
    val createdAt: Long,
    val isDemo: Boolean,
    val isAdmin: Boolean = false
)

@Entity(tableName = "favorites", primaryKeys = ["userId", "tourId"])
data class FavoriteEntity(
    val userId: String,
    val tourId: String,
    val createdAt: Long
)

@Entity(tableName = "bookings")
data class BookingEntity(
    @PrimaryKey val id: String,
    val bookingNumber: String,
    val tourId: String,
    val userId: String,
    val startDate: String,
    val adults: Int,
    val children: Int,
    val fullName: String,
    val phone: String,
    val email: String,
    val comment: String,
    val paymentMethod: String,
    val totalPrice: Int,
    val status: String,
    val createdAt: Long
)

@Entity(tableName = "booking_participants")
data class BookingParticipantEntity(
    @PrimaryKey val id: String,
    val bookingId: String,
    val fullName: String,
    val isChild: Boolean
)

@Entity(tableName = "chats")
data class ChatEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val organizerId: String,
    val organizerName: String,
    val organizerAvatar: String,
    val tourId: String?,
    val lastMessage: String,
    val lastMessageAt: Long,
    val unreadCount: Int,
    val managerOnline: Boolean
)

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey val id: String,
    val chatId: String,
    val sender: String,
    val text: String,
    val imageUri: String,
    val tourId: String?,
    val createdAt: Long,
    val isRead: Boolean
)

@Entity(tableName = "reviews")
data class ReviewEntity(
    @PrimaryKey val id: String,
    val tourId: String,
    val userId: String,
    val userName: String,
    val userAvatar: String,
    val rating: Int,
    val textKk: String,
    val textRu: String,
    val textEn: String,
    val createdAt: Long,
    val photoUri: String
)

@Entity(tableName = "notifications")
data class NotificationEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val titleKk: String,
    val titleRu: String,
    val titleEn: String,
    val bodyKk: String,
    val bodyRu: String,
    val bodyEn: String,
    val createdAt: Long,
    val isRead: Boolean,
    val relatedTourId: String?,
    val relatedBookingId: String?
)
