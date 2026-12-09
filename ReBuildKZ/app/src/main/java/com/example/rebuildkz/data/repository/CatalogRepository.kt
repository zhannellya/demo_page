package com.example.rebuildkz.data.repository

import com.example.rebuildkz.data.dao.AdminLogDao
import com.example.rebuildkz.data.dao.CategoryDao
import com.example.rebuildkz.data.dao.CityDao
import com.example.rebuildkz.data.entity.AdminLogEntity
import com.example.rebuildkz.data.entity.CategoryEntity
import com.example.rebuildkz.data.entity.CityEntity
import com.example.rebuildkz.data.local.toModel
import com.example.rebuildkz.domain.model.Category
import com.example.rebuildkz.domain.model.City
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CatalogRepository(
    private val categoryDao: CategoryDao,
    private val cityDao: CityDao,
    private val adminLogDao: AdminLogDao
) {
    fun observeCategories(): Flow<List<Category>> =
        categoryDao.observeAll().map { it.map { e -> e.toModel() } }

    fun observeCities(): Flow<List<City>> =
        cityDao.observeAll().map { it.map { e -> e.toModel() } }

    suspend fun addCategory(adminId: Long, name: String, iconKey: String): Result<Long> {
        if (name.isBlank()) return Result.failure(IllegalArgumentException("Санат атауы бос болмауы керек"))
        val id = categoryDao.insert(CategoryEntity(nameKk = name.trim(), iconKey = iconKey.ifBlank { "other" }, sortOrder = 99))
        log(adminId, "ADD_CATEGORY", "Санат #$id: ${name.trim()}")
        return Result.success(id)
    }

    suspend fun updateCategory(adminId: Long, category: Category): Result<Unit> {
        if (category.nameKk.isBlank()) return Result.failure(IllegalArgumentException("Санат атауы бос болмауы керек"))
        categoryDao.update(CategoryEntity(category.id, category.nameKk.trim(), category.iconKey, category.sortOrder))
        log(adminId, "UPDATE_CATEGORY", "Санат #${category.id}")
        return Result.success(Unit)
    }

    suspend fun deleteCategory(adminId: Long, category: Category) {
        categoryDao.delete(CategoryEntity(category.id, category.nameKk, category.iconKey, category.sortOrder))
        log(adminId, "DELETE_CATEGORY", "Санат #${category.id} ${category.nameKk}")
    }

    suspend fun addCity(adminId: Long, name: String): Result<Long> {
        if (name.isBlank()) return Result.failure(IllegalArgumentException("Қала атауы бос болмауы керек"))
        val id = cityDao.insert(CityEntity(nameKk = name.trim()))
        log(adminId, "ADD_CITY", "Қала #$id: ${name.trim()}")
        return Result.success(id)
    }

    suspend fun deleteCity(adminId: Long, city: City) {
        cityDao.delete(CityEntity(city.id, city.nameKk))
        log(adminId, "DELETE_CITY", "Қала #${city.id} ${city.nameKk}")
    }

    private suspend fun log(adminId: Long, action: String, details: String) {
        adminLogDao.insert(
            AdminLogEntity(
                adminId = adminId,
                action = action,
                details = details,
                createdAt = System.currentTimeMillis()
            )
        )
    }
}
