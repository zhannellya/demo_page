package com.example.rebuildkz.data.repository

import com.example.rebuildkz.data.dao.FavoriteDao
import com.example.rebuildkz.data.dao.MaterialDao
import com.example.rebuildkz.data.entity.FavoriteEntity
import com.example.rebuildkz.data.local.toModel
import com.example.rebuildkz.domain.model.Material
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

class FavoriteRepository(
    private val favoriteDao: FavoriteDao,
    private val materialDao: MaterialDao
) {
    fun observeIds(userId: Long): Flow<Set<Long>> =
        favoriteDao.observeMaterialIds(userId).map { it.toSet() }

    @OptIn(ExperimentalCoroutinesApi::class)
    fun observeMaterials(userId: Long): Flow<List<Material>> =
        combine(
            favoriteDao.observeMaterialIds(userId),
            materialDao.observeAll()
        ) { ids, materials ->
            val idSet = ids.toSet()
            materials.filter { it.id in idSet }.map { it.toModel() }
        }

    suspend fun toggle(userId: Long, materialId: Long) {
        if (favoriteDao.exists(userId, materialId) > 0) {
            favoriteDao.delete(userId, materialId)
        } else {
            favoriteDao.insert(FavoriteEntity(userId, materialId))
        }
    }
}
