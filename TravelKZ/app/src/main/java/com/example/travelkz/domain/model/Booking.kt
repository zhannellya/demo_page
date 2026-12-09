package com.example.travelkz.domain.model

enum class BookingStatus {
    PENDING,
    CONFIRMED,
    COMPLETED,
    CANCELLED
}

enum class PaymentMethod {
    KASPI,
    CARD,
    CASH
}

data class Booking(
    val id: String,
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
    val paymentMethod: PaymentMethod,
    val totalPrice: Int,
    val status: BookingStatus,
    val createdAt: Long
) {
    val guestCount: Int get() = adults + children
    val isActive: Boolean get() = status == BookingStatus.PENDING || status == BookingStatus.CONFIRMED
}
