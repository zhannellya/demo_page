package com.example.travelkz.domain.model

data class User(
    val id: String,
    val fullName: String,
    val email: String,
    val phone: String,
    val avatarUri: String = "",
    val birthDate: String = "",
    val city: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val isDemo: Boolean = false,
    val isAdmin: Boolean = false
)
