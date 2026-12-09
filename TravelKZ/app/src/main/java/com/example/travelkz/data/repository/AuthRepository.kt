package com.example.travelkz.data.repository

import com.example.travelkz.data.local.PreferencesDataStore
import com.example.travelkz.data.local.db.UserDao
import com.example.travelkz.data.local.db.UserEntity
import com.example.travelkz.data.local.db.toDomain
import com.example.travelkz.data.remote.FirebaseProvider
import com.example.travelkz.domain.model.User
import com.example.travelkz.utils.Constants
import com.example.travelkz.utils.PasswordHasher
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.util.UUID

class AuthRepository(
    private val userDao: UserDao,
    private val prefs: PreferencesDataStore,
    private val firebaseProvider: FirebaseProvider
) {
    val isFirebaseAvailable: Boolean get() = firebaseProvider.isAvailable

    fun observeUser(userId: String): Flow<User?> = userDao.observe(userId).map { it?.toDomain() }

    suspend fun currentUser(userId: String?): User? = userId?.let { userDao.getById(it)?.toDomain() }

    suspend fun login(email: String, password: String): Result<User> {
        val normalized = email.trim().lowercase()
        if (firebaseProvider.isAvailable) {
            runCatching {
                FirebaseAuth.getInstance().signInWithEmailAndPassword(normalized, password).await()
            }
        }
        ensureAdminUser()
        val entity = userDao.getByEmail(normalized) ?: return Result.failure(IllegalArgumentException("not_found"))
        if (!PasswordHasher.verify(password, entity.passwordSalt, entity.passwordHash)) {
            return Result.failure(IllegalArgumentException("password"))
        }
        prefs.setUserId(entity.id)
        return Result.success(entity.toDomain())
    }

    suspend fun register(
        fullName: String,
        phone: String,
        email: String,
        password: String
    ): Result<User> {
        val normalized = email.trim().lowercase()
        if (normalized == Constants.ADMIN_EMAIL || normalized == Constants.LEGACY_DEMO_EMAIL) {
            return Result.failure(IllegalStateException("reserved"))
        }
        if (userDao.getByEmail(normalized) != null) {
            return Result.failure(IllegalStateException("exists"))
        }
        if (firebaseProvider.isAvailable) {
            runCatching {
                FirebaseAuth.getInstance().createUserWithEmailAndPassword(normalized, password).await()
            }
        }
        val salt = PasswordHasher.newSalt()
        val entity = UserEntity(
            id = UUID.randomUUID().toString(),
            fullName = fullName.trim(),
            email = normalized,
            phone = phone.trim(),
            passwordHash = PasswordHasher.hash(password, salt),
            passwordSalt = salt,
            avatarUri = "",
            birthDate = "",
            city = "",
            createdAt = System.currentTimeMillis(),
            isDemo = false,
            isAdmin = false
        )
        userDao.upsert(entity)
        prefs.setUserId(entity.id)
        return Result.success(entity.toDomain())
    }

    suspend fun sendPasswordReset(email: String): Result<Unit> {
        val normalized = email.trim().lowercase()
        if (firebaseProvider.isAvailable) {
            runCatching {
                FirebaseAuth.getInstance().sendPasswordResetEmail(normalized).await()
            }
        }
        return Result.success(Unit)
    }

    suspend fun logout() {
        runCatching { if (firebaseProvider.isAvailable) FirebaseAuth.getInstance().signOut() }
        prefs.setUserId(null)
    }

    suspend fun updateProfile(
        userId: String,
        fullName: String,
        phone: String,
        birthDate: String,
        city: String,
        avatarUri: String
    ) {
        val current = userDao.getById(userId) ?: return
        userDao.upsert(
            current.copy(
                fullName = fullName,
                phone = phone,
                birthDate = birthDate,
                city = city,
                avatarUri = avatarUri
            )
        )
    }

    suspend fun ensureAdminUser() {
        userDao.deleteByEmail(Constants.LEGACY_DEMO_EMAIL)
        val existing = userDao.getByEmail(Constants.ADMIN_EMAIL)
        if (existing != null) {
            if (!existing.isAdmin) {
                userDao.upsert(existing.copy(isAdmin = true, isDemo = false))
            }
            return
        }
        val salt = PasswordHasher.newSalt()
        userDao.upsert(
            UserEntity(
                id = Constants.ADMIN_USER_ID,
                fullName = Constants.ADMIN_FULL_NAME,
                email = Constants.ADMIN_EMAIL,
                phone = Constants.ADMIN_PHONE,
                passwordHash = PasswordHasher.hash(Constants.ADMIN_PASSWORD, salt),
                passwordSalt = salt,
                avatarUri = "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?auto=format&fit=crop&w=400&q=80",
                birthDate = "",
                city = "Алматы",
                createdAt = System.currentTimeMillis(),
                isDemo = false,
                isAdmin = true
            )
        )
    }
}
