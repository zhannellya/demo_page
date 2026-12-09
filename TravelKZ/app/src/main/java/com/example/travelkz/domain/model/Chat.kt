package com.example.travelkz.domain.model

data class Chat(
    val id: String,
    val userId: String,
    val organizerId: String,
    val organizerName: String,
    val organizerAvatar: String,
    val tourId: String?,
    val lastMessage: String,
    val lastMessageAt: Long,
    val unreadCount: Int,
    val managerOnline: Boolean = true
)
