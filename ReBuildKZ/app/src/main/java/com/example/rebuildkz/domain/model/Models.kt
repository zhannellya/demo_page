package com.example.rebuildkz.domain.model

enum class UserRole { USER, ADMIN }

enum class ListingStatus { PENDING, APPROVED, REJECTED, SOLD, ARCHIVED }

enum class ListingCondition { NEW, USED, GOOD }

enum class ComplaintStatus { OPEN, CLOSED }

data class User(
    val id: Long = 0,
    val name: String,
    val email: String,
    val passwordHash: String,
    val phone: String,
    val role: UserRole = UserRole.USER,
    val isBlocked: Boolean = false,
    val createdAt: Long = 0
)

data class Category(
    val id: Long = 0,
    val nameKk: String,
    val iconKey: String,
    val sortOrder: Int = 0
)

data class City(
    val id: Long = 0,
    val nameKk: String
)

data class Material(
    val id: Long = 0,
    val sellerId: Long,
    val title: String,
    val description: String,
    val categoryId: Long,
    val quantity: Double,
    val unit: String,
    val condition: ListingCondition,
    val price: Double,
    val isFree: Boolean,
    val cityId: Long,
    val address: String,
    val phone: String,
    val photos: List<String>,
    val status: ListingStatus,
    val rejectionReason: String? = null,
    val createdAt: Long = 0,
    val updatedAt: Long = 0
)

data class Favorite(
    val userId: Long,
    val materialId: Long
)

data class Chat(
    val id: Long = 0,
    val materialId: Long,
    val buyerId: Long,
    val sellerId: Long,
    val lastMessage: String = "",
    val updatedAt: Long = 0
)

data class ChatPreview(
    val chat: Chat,
    val materialTitle: String,
    val otherUserName: String
)

data class Message(
    val id: Long = 0,
    val chatId: Long,
    val senderId: Long,
    val text: String,
    val createdAt: Long = 0
)

data class Complaint(
    val id: Long = 0,
    val reporterId: Long,
    val materialId: Long,
    val reason: String,
    val status: ComplaintStatus = ComplaintStatus.OPEN,
    val createdAt: Long = 0
)

data class AdminLog(
    val id: Long = 0,
    val adminId: Long,
    val action: String,
    val details: String,
    val createdAt: Long = 0
)

data class DashboardStats(
    val users: Int,
    val allListings: Int,
    val pending: Int,
    val free: Int,
    val complaints: Int
)

data class MaterialFilters(
    val query: String = "",
    val cityId: Long? = null,
    val categoryId: Long? = null,
    val condition: ListingCondition? = null,
    val isFree: Boolean? = null,
    val minPrice: Double? = null,
    val maxPrice: Double? = null
)

data class ListingDraft(
    val title: String = "",
    val description: String = "",
    val categoryId: Long? = null,
    val quantity: String = "",
    val unit: String = "дана",
    val condition: ListingCondition = ListingCondition.USED,
    val price: String = "",
    val isFree: Boolean = false,
    val cityId: Long? = null,
    val address: String = "",
    val phone: String = "",
    val photos: List<String> = emptyList()
)
