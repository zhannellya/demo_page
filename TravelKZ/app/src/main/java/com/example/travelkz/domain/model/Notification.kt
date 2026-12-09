package com.example.travelkz.domain.model

data class Notification(
    val id: String,
    val userId: String,
    val title: LocalizedText,
    val body: LocalizedText,
    val createdAt: Long,
    val isRead: Boolean = false,
    val relatedTourId: String? = null,
    val relatedBookingId: String? = null
)
