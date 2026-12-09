package com.example.travelkz.domain.model

data class BookingParticipant(
    val id: String,
    val bookingId: String,
    val fullName: String,
    val isChild: Boolean
)
