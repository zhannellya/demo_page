package com.example.rebuildkz.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rebuildkz.data.repository.AuthRepository
import com.example.rebuildkz.data.repository.CatalogRepository
import com.example.rebuildkz.data.repository.MaterialRepository
import com.example.rebuildkz.domain.model.Category
import com.example.rebuildkz.domain.model.City
import com.example.rebuildkz.domain.model.ListingStatus
import com.example.rebuildkz.domain.model.Material
import com.example.rebuildkz.domain.model.User
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class ProfileViewModel(
    private val authRepository: AuthRepository,
    private val materialRepository: MaterialRepository,
    catalogRepository: CatalogRepository
) : ViewModel() {
    val user: StateFlow<User?> = authRepository.currentUser.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), null
    )
    val myListings: StateFlow<List<Material>> = user.flatMapLatest { u ->
        if (u == null) flowOf(emptyList()) else materialRepository.observeBySeller(u.id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    val categories: StateFlow<List<Category>> = catalogRepository.observeCategories().stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList()
    )
    val cities: StateFlow<List<City>> = catalogRepository.observeCities().stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList()
    )

    fun logout() {
        viewModelScope.launch { authRepository.logout() }
    }

    fun delete(id: Long) {
        val u = user.value ?: return
        viewModelScope.launch { materialRepository.deleteOwn(u, id) }
    }

    fun setStatus(id: Long, status: ListingStatus) {
        val u = user.value ?: return
        viewModelScope.launch { materialRepository.setStatus(u, id, status) }
    }
}
