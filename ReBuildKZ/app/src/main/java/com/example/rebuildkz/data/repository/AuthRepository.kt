package com.example.rebuildkz.data.repository

import com.example.rebuildkz.data.dao.UserDao
import com.example.rebuildkz.data.entity.UserEntity
import com.example.rebuildkz.data.local.SessionStore
import com.example.rebuildkz.data.local.toModel
import com.example.rebuildkz.domain.model.User
import com.example.rebuildkz.domain.model.UserRole
import com.example.rebuildkz.domain.usecase.AuthRules
import com.example.rebuildkz.util.PasswordHasher
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map

class AuthRepository(
    private val userDao: UserDao,
    private val sessionStore: SessionStore
) {
    @OptIn(ExperimentalCoroutinesApi::class)
    val currentUser: Flow<User?> = sessionStore.userId.flatMapLatest { id ->
        if (id == 0L) flowOf(null)
        else userDao.observeById(id).map { it?.toModel() }
    }

    suspend fun login(email: String, password: String): Result<User> {
        val validation = AuthRules.validateLogin(email, password)
        if (!validation.isValid) return Result.failure(IllegalArgumentException(validation.firstError))
        val entity = userDao.getByEmail(email.trim().lowercase())
            ?: return Result.failure(IllegalArgumentException("Электрондық пошта немесе құпиясөз қате"))
        if (!PasswordHasher.matches(password, entity.passwordHash)) {
            return Result.failure(IllegalArgumentException("Электрондық пошта немесе құпиясөз қате"))
        }
        sessionStore.setUserId(entity.id)
        return Result.success(entity.toModel())
    }

    suspend fun register(name: String, email: String, password: String, phone: String): Result<User> {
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
                role = UserRole.USER.name,
                createdAt = System.currentTimeMillis()
            )
        )
        sessionStore.setUserId(id)
        val user = userDao.getById(id)?.toModel()
            ?: return Result.failure(IllegalStateException("Тіркелу сәтсіз"))
        return Result.success(user)
    }

    suspend fun logout() {
        sessionStore.clear()
    }
}
