package com.example.rebuildkz.data.repository

import com.example.rebuildkz.data.dao.AdminLogDao
import com.example.rebuildkz.data.local.toModel
import com.example.rebuildkz.domain.model.AdminLog
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AdminLogRepository(
    private val adminLogDao: AdminLogDao
) {
    fun observeAll(): Flow<List<AdminLog>> =
        adminLogDao.observeAll().map { it.map { e -> e.toModel() } }
}
