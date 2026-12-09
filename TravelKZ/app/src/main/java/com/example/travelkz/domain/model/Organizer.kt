package com.example.travelkz.domain.model

data class Organizer(
    val id: String,
    val name: String,
    val phone: String,
    val avatarUrl: String,
    val about: LocalizedText
)
