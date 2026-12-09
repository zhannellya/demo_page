package com.example.travelkz.domain.model

data class Organizer(
    val id: String,
    val name: String,
    val phone: String,
    val avatarUrl: String,
    val about: LocalizedText
)

data class TourDay(
    val day: Int,
    val title: LocalizedText,
    val description: LocalizedText
)

data class Tour(
    val id: String,
    val name: LocalizedText,
    val regionId: String,
    val categoryId: String,
    val durationDays: Int,
    val pricePerPerson: Int,
    val rating: Float,
    val reviewCount: Int,
    val images: List<TourImage>,
    val description: LocalizedText,
    val latitude: Double,
    val longitude: Double,
    val locationName: LocalizedText,
    val program: List<TourDay>,
    val included: List<LocalizedText>,
    val excluded: List<LocalizedText>,
    val packingList: List<LocalizedText>,
    val safetyRules: List<LocalizedText>,
    val organizer: Organizer,
    val availableSpots: Int,
    val availableDates: List<String>,
    val maxGroupSize: Int,
    val isPopular: Boolean = false,
    val isSpecialOffer: Boolean = false
) {
    val coverImage: String get() = images.firstOrNull()?.url.orEmpty()
}
