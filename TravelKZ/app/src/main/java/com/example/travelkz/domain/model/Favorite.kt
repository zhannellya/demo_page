package com.example.travelkz.domain.model

data class Favorite(
    val userId: String,
    val tourId: String,
    val createdAt: Long
)
