package com.example.travelkz.data.repository

import com.example.travelkz.data.local.db.FavoriteDao
import com.example.travelkz.data.local.db.FavoriteEntity
import com.example.travelkz.data.local.db.toDomain
import com.example.travelkz.domain.model.Favorite
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RoomFavoriteDataSource(private val dao: FavoriteDao) : FavoriteLocalDataSource {
    override fun observe(userId: String): Flow<List<Favorite>> =
        dao.observe(userId).map { list -> list.map { it.toDomain() } }

    override suspend fun isFavorite(userId: String, tourId: String): Boolean =
        dao.count(userId, tourId) > 0

    override suspend fun add(userId: String, tourId: String) {
        dao.insert(FavoriteEntity(userId, tourId, System.currentTimeMillis()))
    }

    override suspend fun remove(userId: String, tourId: String) {
        dao.delete(userId, tourId)
    }
}

class FavoriteRepository(private val source: FavoriteLocalDataSource) {
    fun observe(userId: String): Flow<List<Favorite>> = source.observe(userId)

    suspend fun isFavorite(userId: String, tourId: String): Boolean =
        source.isFavorite(userId, tourId)

    suspend fun toggle(userId: String, tourId: String): Boolean {
        return if (source.isFavorite(userId, tourId)) {
            source.remove(userId, tourId)
            false
        } else {
            source.add(userId, tourId)
            true
        }
    }
}
