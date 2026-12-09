package com.example.travelkz.domain.model

data class Review(
    val id: String,
    val tourId: String,
    val userId: String,
    val userName: String,
    val userAvatar: String,
    val rating: Int,
    val text: LocalizedText,
    val createdAt: Long,
    val photoUri: String = ""
)
