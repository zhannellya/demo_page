package com.example.rebuildkz.data.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "users", indices = [Index(value = ["email"], unique = true)])
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val email: String,
    val passwordHash: String,
    val phone: String,
    val role: String,
    val isBlocked: Boolean = false,
    val createdAt: Long
)

@Entity(tableName = "categories")
data class CategoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val nameKk: String,
    val iconKey: String,
    val sortOrder: Int = 0
)

@Entity(tableName = "cities")
data class CityEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val nameKk: String
)

@Entity(tableName = "materials", indices = [Index("sellerId"), Index("categoryId"), Index("cityId"), Index("status")])
data class MaterialEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val sellerId: Long,
    val title: String,
    val description: String,
    val categoryId: Long,
    val quantity: Double,
    val unit: String,
    val condition: String,
    val price: Double,
    val isFree: Boolean,
    val cityId: Long,
    val address: String,
    val phone: String,
    val photos: String,
    val status: String,
    val rejectionReason: String? = null,
    val createdAt: Long,
    val updatedAt: Long
)

@Entity(tableName = "favorites", primaryKeys = ["userId", "materialId"])
data class FavoriteEntity(
    val userId: Long,
    val materialId: Long
)

@Entity(tableName = "chats", indices = [Index("materialId"), Index("buyerId"), Index("sellerId")])
data class ChatEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val materialId: Long,
    val buyerId: Long,
    val sellerId: Long,
    val lastMessage: String = "",
    val updatedAt: Long
)

@Entity(tableName = "messages", indices = [Index("chatId")])
data class MessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val chatId: Long,
    val senderId: Long,
    val text: String,
    val createdAt: Long
)

@Entity(tableName = "complaints", indices = [Index("materialId"), Index("status")])
data class ComplaintEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val reporterId: Long,
    val materialId: Long,
    val reason: String,
    val status: String,
    val createdAt: Long
)

@Entity(tableName = "admin_logs")
data class AdminLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val adminId: Long,
    val action: String,
    val details: String,
    val createdAt: Long
)
