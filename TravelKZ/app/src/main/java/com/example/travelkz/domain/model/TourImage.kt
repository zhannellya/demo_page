package com.example.travelkz.domain.model

data class TourImage(
    val id: String,
    val tourId: String,
    val url: String,
    val caption: LocalizedText = LocalizedText.all("")
)
