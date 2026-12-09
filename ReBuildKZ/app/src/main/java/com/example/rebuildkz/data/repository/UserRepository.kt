package com.example.rebuildkz.data.repository

import com.example.rebuildkz.data.dao.AdminLogDao
import com.example.rebuildkz.data.dao.UserDao
import com.example.rebuildkz.data.entity.AdminLogEntity
import com.example.rebuildkz.data.entity.UserEntity
import com.example.rebuildkz.data.local.toModel
import com.example.rebuildkz.domain.model.User
import com.example.rebuildkz.domain.model.UserRole
import com.example.rebuildkz.domain.usecase.AuthRules
import com.example.rebuildkz.util.PasswordHasher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserRepository(
    private val userDao: UserDao,
    private val adminLogDao: AdminLogDao
) {
    fun observeUsers(): Flow<List<User>> = userDao.observeAll().map { list -> list.map { it.toModel() } }

    fun observe(id: Long): Flow<User?> = userDao.observeById(id).map { it?.toModel() }

    suspend fun get(id: Long): User? = userDao.getById(id)?.toModel()

    suspend fun count(): Int = userDao.count()

    suspend fun setBlocked(adminId: Long, userId: Long, blocked: Boolean) {
        userDao.setBlocked(userId, blocked)
        adminLogDao.insert(
            AdminLogEntity(
                adminId = adminId,
                action = if (blocked) "BLOCK_USER" else "UNBLOCK_USER",
                details = "Пайдаланушы #$userId",
                createdAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun setRole(adminId: Long, userId: Long, role: UserRole) {
        userDao.setRole(userId, role.name)
        adminLogDao.insert(
            AdminLogEntity(
                adminId = adminId,
                action = "CHANGE_ROLE",
                details = "Пайдаланушы #$userId → ${role.name}",
                createdAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun addAdmin(adminId: Long, name: String, email: String, password: String, phone: String): Result<Long> {
        val validation = AuthRules.validateRegister(name, email, password, phone)
        if (!validation.isValid) return Result.failure(IllegalArgumentException(validation.firstError))
        val normalized = email.trim().lowercase()
        if (userDao.getByEmail(normalized) != null) {
            return Result.failure(IllegalArgumentException("Бұл пошта бұрын тіркелген"))
        }
        val id = userDao.insert(
            UserEntity(
                name = name.trim(),
                email = normalized,
                passwordHash = PasswordHasher.hash(password),
                phone = phone.trim(),
                role = UserRole.ADMIN.name,
                createdAt = System.currentTimeMillis()
            )
        )
        adminLogDao.insert(
            AdminLogEntity(
                adminId = adminId,
                action = "ADD_ADMIN",
                details = "Жаңа әкімші #$id ($normalized)",
                createdAt = System.currentTimeMillis()
            )
        )
        return Result.success(id)
    }
}
