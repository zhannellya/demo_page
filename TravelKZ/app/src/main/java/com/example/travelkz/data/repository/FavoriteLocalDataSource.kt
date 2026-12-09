package com.example.travelkz.data.repository

import com.example.travelkz.domain.model.Favorite
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

interface FavoriteLocalDataSource {
    fun observe(userId: String): Flow<List<Favorite>>
    suspend fun isFavorite(userId: String, tourId: String): Boolean
    suspend fun add(userId: String, tourId: String)
    suspend fun remove(userId: String, tourId: String)
}

class InMemoryFavoriteDataSource : FavoriteLocalDataSource {
    private val items = MutableStateFlow<List<Favorite>>(emptyList())

    override fun observe(userId: String): Flow<List<Favorite>> =
        items.map { list -> list.filter { it.userId == userId } }

    override suspend fun isFavorite(userId: String, tourId: String): Boolean =
        items.value.any { it.userId == userId && it.tourId == tourId }

    override suspend fun add(userId: String, tourId: String) {
        items.update { current ->
            if (current.any { it.userId == userId && it.tourId == tourId }) current
            else current + Favorite(userId, tourId, System.currentTimeMillis())
        }
    }

    override suspend fun remove(userId: String, tourId: String) {
        items.update { current -> current.filterNot { it.userId == userId && it.tourId == tourId } }
    }
}
