package com.example.travelkz.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travelkz.data.repository.FavoriteRepository
import com.example.travelkz.data.repository.TourRepository
import com.example.travelkz.domain.model.Tour
import com.example.travelkz.utils.TourFilter
import com.example.travelkz.utils.TourFilterState
import com.example.travelkz.utils.TourSort
import com.example.travelkz.utils.TourViewMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ToursUiState(
    val tours: List<Tour> = emptyList(),
    val favorites: Set<String> = emptySet(),
    val filter: TourFilterState = TourFilterState(),
    val viewMode: TourViewMode = TourViewMode.LIST,
    val loading: Boolean = true
)

class ToursViewModel(
    tourRepository: TourRepository,
    private val favoriteRepository: FavoriteRepository,
    private val userId: String
) : ViewModel() {
    private val filter = MutableStateFlow(TourFilterState())
    private val viewMode = MutableStateFlow(TourViewMode.LIST)

    val state = combine(
        tourRepository.observeTours(),
        favoriteRepository.observe(userId),
        filter,
        viewMode
    ) { tours, favorites, currentFilter, mode ->
        ToursUiState(
            tours = TourFilter.apply(tours, currentFilter),
            favorites = favorites.map { it.tourId }.toSet(),
            filter = currentFilter,
            viewMode = mode,
            loading = false
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ToursUiState())

    fun setQuery(value: String) = filter.update { it.copy(query = value) }
    fun setRegion(id: String?) = filter.update { it.copy(regionId = id) }
    fun setCategory(id: String?) = filter.update { it.copy(categoryId = id) }
    fun setSort(sort: TourSort) = filter.update { it.copy(sort = sort) }
    fun setPrice(min: Int?, max: Int?) = filter.update { it.copy(minPrice = min, maxPrice = max) }
    fun setRating(min: Float?) = filter.update { it.copy(minRating = min) }
    fun setDuration(min: Int?, max: Int?) = filter.update { it.copy(minDuration = min, maxDuration = max) }
    fun clearFilters() { filter.value = TourFilterState() }
    fun setViewMode(mode: TourViewMode) { viewMode.value = mode }
    fun toggleFavorite(tourId: String) = viewModelScope.launch {
        favoriteRepository.toggle(userId, tourId)
    }

    private fun MutableStateFlow<TourFilterState>.update(block: (TourFilterState) -> TourFilterState) {
        value = block(value)
    }
}
