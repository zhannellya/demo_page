package com.example.rebuildkz.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rebuildkz.data.repository.AuthRepository
import com.example.rebuildkz.data.repository.CatalogRepository
import com.example.rebuildkz.data.repository.FavoriteRepository
import com.example.rebuildkz.data.repository.MaterialRepository
import com.example.rebuildkz.domain.model.Category
import com.example.rebuildkz.domain.model.City
import com.example.rebuildkz.domain.model.ListingCondition
import com.example.rebuildkz.domain.model.Material
import com.example.rebuildkz.domain.model.MaterialFilters
import com.example.rebuildkz.domain.model.User
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class SearchViewModel(
    authRepository: AuthRepository,
    private val materialRepository: MaterialRepository,
    catalogRepository: CatalogRepository,
    private val favoriteRepository: FavoriteRepository
) : ViewModel() {
    val user: StateFlow<User?> = authRepository.currentUser.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), null
    )
    val categories: StateFlow<List<Category>> = catalogRepository.observeCategories().stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList()
    )
    val cities: StateFlow<List<City>> = catalogRepository.observeCities().stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList()
    )

    private val _filters = MutableStateFlow(MaterialFilters())
    val filters: StateFlow<MaterialFilters> = _filters.asStateFlow()

    val results: StateFlow<List<Material>> = _filters.flatMapLatest { materialRepository.search(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val favoriteIds: StateFlow<Set<Long>> = user.flatMapLatest { u ->
        if (u == null) flowOf(emptySet()) else favoriteRepository.observeIds(u.id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptySet())

    fun setQuery(query: String) {
        _filters.value = _filters.value.copy(query = query)
    }

    fun setCity(id: Long?) {
        _filters.value = _filters.value.copy(cityId = id)
    }

    fun setCategory(id: Long?) {
        _filters.value = _filters.value.copy(categoryId = id)
    }

    fun setCondition(condition: ListingCondition?) {
        _filters.value = _filters.value.copy(condition = condition)
    }

    fun setFree(isFree: Boolean?) {
        _filters.value = _filters.value.copy(isFree = isFree)
    }

    fun setPrice(min: Double?, max: Double?) {
        _filters.value = _filters.value.copy(minPrice = min, maxPrice = max)
    }

    fun clearFilters() {
        _filters.value = MaterialFilters(query = _filters.value.query)
    }

    fun toggleFavorite(materialId: Long) {
        val u = user.value ?: return
        viewModelScope.launch { favoriteRepository.toggle(u.id, materialId) }
    }
}
