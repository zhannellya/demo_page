package com.example.rebuildkz.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.rebuildkz.AppContainer
import com.example.rebuildkz.ui.admin.AdminViewModel
import com.example.rebuildkz.ui.auth.AuthViewModel
import com.example.rebuildkz.ui.chat.ChatViewModel
import com.example.rebuildkz.ui.favorites.FavoritesViewModel
import com.example.rebuildkz.ui.home.HomeViewModel
import com.example.rebuildkz.ui.material.MaterialViewModel
import com.example.rebuildkz.ui.profile.ProfileViewModel
import com.example.rebuildkz.ui.search.SearchViewModel

class AppViewModelFactory(
    private val container: AppContainer
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val vm = when {
            modelClass.isAssignableFrom(AuthViewModel::class.java) ->
                AuthViewModel(container.authRepository)
            modelClass.isAssignableFrom(HomeViewModel::class.java) ->
                HomeViewModel(
                    container.authRepository,
                    container.materialRepository,
                    container.catalogRepository,
                    container.favoriteRepository
                )
            modelClass.isAssignableFrom(SearchViewModel::class.java) ->
                SearchViewModel(
                    container.authRepository,
                    container.materialRepository,
                    container.catalogRepository,
                    container.favoriteRepository
                )
            modelClass.isAssignableFrom(MaterialViewModel::class.java) ->
                MaterialViewModel(
                    container.authRepository,
                    container.materialRepository,
                    container.catalogRepository,
                    container.favoriteRepository,
                    container.chatRepository,
                    container.complaintRepository,
                    container.userRepository
                )
            modelClass.isAssignableFrom(FavoritesViewModel::class.java) ->
                FavoritesViewModel(
                    container.authRepository,
                    container.catalogRepository,
                    container.favoriteRepository
                )
            modelClass.isAssignableFrom(ChatViewModel::class.java) ->
                ChatViewModel(container.authRepository, container.chatRepository)
            modelClass.isAssignableFrom(ProfileViewModel::class.java) ->
                ProfileViewModel(
                    container.authRepository,
                    container.materialRepository,
                    container.catalogRepository
                )
            modelClass.isAssignableFrom(AdminViewModel::class.java) ->
                AdminViewModel(
                    container.authRepository,
                    container.userRepository,
                    container.materialRepository,
                    container.catalogRepository,
                    container.complaintRepository,
                    container.adminLogRepository
                )
            else -> throw IllegalArgumentException("Unknown ViewModel ${modelClass.name}")
        }
        return vm as T
    }
}
