package com.example.rebuildkz.data.local

import com.example.rebuildkz.data.entity.AdminLogEntity
import com.example.rebuildkz.data.entity.CategoryEntity
import com.example.rebuildkz.data.entity.ChatEntity
import com.example.rebuildkz.data.entity.CityEntity
import com.example.rebuildkz.data.entity.ComplaintEntity
import com.example.rebuildkz.data.entity.FavoriteEntity
import com.example.rebuildkz.data.entity.MaterialEntity
import com.example.rebuildkz.data.entity.MessageEntity
import com.example.rebuildkz.data.entity.UserEntity
import com.example.rebuildkz.domain.model.AdminLog
import com.example.rebuildkz.domain.model.Category
import com.example.rebuildkz.domain.model.Chat
import com.example.rebuildkz.domain.model.City
import com.example.rebuildkz.domain.model.Complaint
import com.example.rebuildkz.domain.model.ComplaintStatus
import com.example.rebuildkz.domain.model.Favorite
import com.example.rebuildkz.domain.model.ListingCondition
import com.example.rebuildkz.domain.model.ListingStatus
import com.example.rebuildkz.domain.model.Material
import com.example.rebuildkz.domain.model.Message
import com.example.rebuildkz.domain.model.User
import com.example.rebuildkz.domain.model.UserRole

fun UserEntity.toModel() = User(
    id = id,
    name = name,
    email = email,
    passwordHash = passwordHash,
    phone = phone,
    role = UserRole.valueOf(role),
    isBlocked = isBlocked,
    createdAt = createdAt
)

fun User.toEntity() = UserEntity(
    id = id,
    name = name,
    email = email,
    passwordHash = passwordHash,
    phone = phone,
    role = role.name,
    isBlocked = isBlocked,
    createdAt = createdAt
)

fun CategoryEntity.toModel() = Category(id, nameKk, iconKey, sortOrder)
fun Category.toEntity() = CategoryEntity(id, nameKk, iconKey, sortOrder)

fun CityEntity.toModel() = City(id, nameKk)
fun City.toEntity() = CityEntity(id, nameKk)

fun MaterialEntity.toModel() = Material(
    id = id,
    sellerId = sellerId,
    title = title,
    description = description,
    categoryId = categoryId,
    quantity = quantity,
    unit = unit,
    condition = ListingCondition.valueOf(condition),
    price = price,
    isFree = isFree,
    cityId = cityId,
    address = address,
    phone = phone,
    photos = if (photos.isBlank()) emptyList() else photos.split(",").filter { it.isNotBlank() },
    status = ListingStatus.valueOf(status),
    rejectionReason = rejectionReason,
    createdAt = createdAt,
    updatedAt = updatedAt
)

fun Material.toEntity() = MaterialEntity(
    id = id,
    sellerId = sellerId,
    title = title,
    description = description,
    categoryId = categoryId,
    quantity = quantity,
    unit = unit,
    condition = condition.name,
    price = price,
    isFree = isFree,
    cityId = cityId,
    address = address,
    phone = phone,
    photos = photos.joinToString(","),
    status = status.name,
    rejectionReason = rejectionReason,
    createdAt = createdAt,
    updatedAt = updatedAt
)

fun FavoriteEntity.toModel() = Favorite(userId, materialId)
fun ChatEntity.toModel() = Chat(id, materialId, buyerId, sellerId, lastMessage, updatedAt)
fun Chat.toEntity() = ChatEntity(id, materialId, buyerId, sellerId, lastMessage, updatedAt)
fun MessageEntity.toModel() = Message(id, chatId, senderId, text, createdAt)
fun Message.toEntity() = MessageEntity(id, chatId, senderId, text, createdAt)
fun ComplaintEntity.toModel() = Complaint(
    id, reporterId, materialId, reason, ComplaintStatus.valueOf(status), createdAt
)
fun AdminLogEntity.toModel() = AdminLog(id, adminId, action, details, createdAt)
