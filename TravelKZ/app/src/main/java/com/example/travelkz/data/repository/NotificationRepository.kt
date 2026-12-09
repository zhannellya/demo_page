package com.example.travelkz.data.repository

import com.example.travelkz.data.local.db.NotificationDao
import com.example.travelkz.data.local.db.NotificationEntity
import com.example.travelkz.data.local.db.toDomain
import com.example.travelkz.domain.model.Notification
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

class NotificationRepository(
    private val dao: NotificationDao
) {
    fun observe(userId: String): Flow<List<Notification>> =
        dao.observe(userId).map { list -> list.map { it.toDomain() } }

    suspend fun addBookingNotification(userId: String, bookingNumber: String, tourName: String) {
        dao.insert(
            NotificationEntity(
                id = UUID.randomUUID().toString(),
                userId = userId,
                titleKk = "Бронь жасалды",
                titleRu = "Бронь создана",
                titleEn = "Booking created",
                bodyKk = "$tourName турына $bookingNumber нөмірлі бронь расталды.",
                bodyRu = "Бронь $bookingNumber на тур $tourName подтверждена.",
                bodyEn = "Booking $bookingNumber for $tourName is confirmed.",
                createdAt = System.currentTimeMillis(),
                isRead = false,
                relatedTourId = null,
                relatedBookingId = null
            )
        )
    }

    suspend fun seedWelcome(userId: String) {
        dao.insert(
            NotificationEntity(
                id = "welcome-$userId",
                userId = userId,
                titleKk = "TravelKZ-ға қош келдіңіз!",
                titleRu = "Добро пожаловать в TravelKZ!",
                titleEn = "Welcome to TravelKZ!",
                bodyKk = "Қазақстанды бірге ашайық. Танымал турларды қарап шығыңыз.",
                bodyRu = "Откроем Казахстан вместе. Посмотрите популярные туры.",
                bodyEn = "Let's discover Kazakhstan together. Browse popular tours.",
                createdAt = System.currentTimeMillis(),
                isRead = false,
                relatedTourId = null,
                relatedBookingId = null
            )
        )
    }

    suspend fun markAllRead(userId: String) = dao.markAllRead(userId)
}
