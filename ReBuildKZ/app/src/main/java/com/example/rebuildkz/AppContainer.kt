package com.example.rebuildkz

import android.content.Context
import com.example.rebuildkz.data.local.AppDatabase
import com.example.rebuildkz.data.local.SessionStore
import com.example.rebuildkz.data.repository.AdminLogRepository
import com.example.rebuildkz.data.repository.AuthRepository
import com.example.rebuildkz.data.repository.CatalogRepository
import com.example.rebuildkz.data.repository.ChatRepository
import com.example.rebuildkz.data.repository.ComplaintRepository
import com.example.rebuildkz.data.repository.FavoriteRepository
import com.example.rebuildkz.data.repository.MaterialRepository
import com.example.rebuildkz.data.repository.UserRepository
import com.example.rebuildkz.data.seed.SeedData
import com.example.rebuildkz.ui.AppViewModelFactory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class AppContainer(context: Context) {
    private val appContext = context.applicationContext
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    val database: AppDatabase = AppDatabase.get(appContext)
    val sessionStore = SessionStore(appContext)

    val authRepository = AuthRepository(database.userDao(), sessionStore)
    val userRepository = UserRepository(database.userDao(), database.adminLogDao())
    val materialRepository = MaterialRepository(database.materialDao(), database.adminLogDao())
    val catalogRepository = CatalogRepository(
        database.categoryDao(),
        database.cityDao(),
        database.adminLogDao()
    )
    val favoriteRepository = FavoriteRepository(database.favoriteDao(), database.materialDao())
    val chatRepository = ChatRepository(
        database.chatDao(),
        database.messageDao(),
        database.userDao(),
        database.materialDao()
    )
    val complaintRepository = ComplaintRepository(database.complaintDao(), database.adminLogDao())
    val adminLogRepository = AdminLogRepository(database.adminLogDao())

    val factory = AppViewModelFactory(this)

    init {
        scope.launch {
            if (database.userDao().count() == 0) {
                SeedData.populate(database)
            }
        }
    }
}
