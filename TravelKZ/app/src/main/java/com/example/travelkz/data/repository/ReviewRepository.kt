package com.example.travelkz.data.repository

import com.example.travelkz.data.demo.DemoTours
import com.example.travelkz.data.local.db.ReviewDao
import com.example.travelkz.data.local.db.toDomain
import com.example.travelkz.data.local.db.toEntity
import com.example.travelkz.domain.model.LocalizedText
import com.example.travelkz.domain.model.Review
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

class ReviewRepository(
    private val reviewDao: ReviewDao
) {
    fun observeForTour(tourId: String): Flow<List<Review>> =
        reviewDao.observeForTour(tourId).map { local ->
            val demo = DemoTours.reviews.filter { it.tourId == tourId }
            local.map { it.toDomain() } + demo
        }

    fun observeForUser(userId: String): Flow<List<Review>> =
        reviewDao.observeForUser(userId).map { list -> list.map { it.toDomain() } }

    suspend fun add(
        tourId: String,
        userId: String,
        userName: String,
        userAvatar: String,
        rating: Int,
        text: String,
        photoUri: String
    ) {
        val localized = LocalizedText(text, text, text)
        reviewDao.insert(
            Review(
                id = UUID.randomUUID().toString(),
                tourId = tourId,
                userId = userId,
                userName = userName,
                userAvatar = userAvatar,
                rating = rating,
                text = localized,
                createdAt = System.currentTimeMillis(),
                photoUri = photoUri
            ).toEntity()
        )
    }
}
