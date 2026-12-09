package com.example.travelkz.domain.model

enum class MessageSender {
    USER,
    MANAGER
}

data class Message(
    val id: String,
    val chatId: String,
    val sender: MessageSender,
    val text: String,
    val imageUri: String = "",
    val tourId: String? = null,
    val createdAt: Long,
    val isRead: Boolean = false
)
