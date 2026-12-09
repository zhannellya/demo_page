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
        ensureDemoUser()
        val entity = userDao.getByEmail(normalized) ?: return Result.failure(IllegalArgumentException("not_found"))
        if (!PasswordHasher.verify(password, entity.passwordSalt, entity.passwordHash)) {
            return Result.failure(IllegalArgumentException("password"))
        }
        prefs.setUserId(entity.id)
        return Result.success(entity.toDomain())
    }

    suspend fun loginDemo(): Result<User> = login(Constants.DEMO_EMAIL, Constants.DEMO_PASSWORD)

    suspend fun register(
        fullName: String,
        phone: String,
        email: String,
        password: String
    ): Result<User> {
        val normalized = email.trim().lowercase()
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
            isDemo = false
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
        return if (userDao.getByEmail(normalized) != null || normalized == Constants.DEMO_EMAIL) {
            Result.success(Unit)
        } else {
            Result.success(Unit)
        }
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

    suspend fun ensureDemoUser() {
        if (userDao.getByEmail(Constants.DEMO_EMAIL) != null) return
        val salt = PasswordHasher.newSalt()
        userDao.upsert(
            UserEntity(
                id = Constants.DEMO_USER_ID,
                fullName = Constants.DEMO_FULL_NAME,
                email = Constants.DEMO_EMAIL,
                phone = Constants.DEMO_PHONE,
                passwordHash = PasswordHasher.hash(Constants.DEMO_PASSWORD, salt),
                passwordSalt = salt,
                avatarUri = "https://images.unsplash.com/photo-1544005313-94ddf0286df2?auto=format&fit=crop&w=400&q=80",
                birthDate = "1996-04-12",
                city = "Алматы",
                createdAt = System.currentTimeMillis(),
                isDemo = true
            )
        )
    }
}
