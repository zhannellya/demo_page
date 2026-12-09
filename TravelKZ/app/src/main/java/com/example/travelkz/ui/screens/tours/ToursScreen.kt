package com.example.travelkz.ui.screens.tours

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.ViewList
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.travelkz.data.demo.CatalogData
import com.example.travelkz.di.LocalAppContainer
import com.example.travelkz.ui.components.CategoryItem
import com.example.travelkz.ui.components.EmptyState
import com.example.travelkz.ui.components.RegionChip
import com.example.travelkz.ui.components.TourCard
import com.example.travelkz.ui.components.TravelKZSearchBar
import com.example.travelkz.ui.l10n.LocalStrings
import com.example.travelkz.utils.TourSort
import com.example.travelkz.utils.TourViewMode
import com.example.travelkz.utils.viewModelFactory
import com.example.travelkz.viewmodel.ToursViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ToursScreen(
    userId: String,
    initialCategory: String? = null,
    initialRegion: String? = null,
    onTour: (String) -> Unit
) {
    val strings = LocalStrings.current
    val container = LocalAppContainer.current
    val vm: ToursViewModel = viewModel(
        factory = viewModelFactory {
            ToursViewModel(container.tourRepository, container.favoriteRepository, userId)
        }
    )
    val state by vm.state.collectAsStateWithLifecycle()
    var filtersOpen by remember { mutableStateOf(false) }
    var sortOpen by remember { mutableStateOf(false) }

    remember(initialCategory, initialRegion) {
        initialCategory?.let { vm.setCategory(it) }
        initialRegion?.let { vm.setRegion(it) }
        true
    }

    Column(Modifier.fillMaxSize()) {
        TravelKZSearchBar(
            value = state.filter.query,
            onValueChange = vm::setQuery,
            modifier = Modifier.padding(16.dp)
        )
        Row(Modifier.padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { filtersOpen = true }) { Icon(Icons.Outlined.FilterList, contentDescription = strings.filters) }
            TextButton(onClick = { sortOpen = true }) { Text(strings.sortBy) }
            DropdownMenu(sortOpen, onDismissRequest = { sortOpen = false }) {
                DropdownMenuItem({ Text(strings.sortPopular) }, { vm.setSort(TourSort.POPULAR); sortOpen = false })
                DropdownMenuItem({ Text(strings.sortPriceAsc) }, { vm.setSort(TourSort.PRICE_ASC); sortOpen = false })
                DropdownMenuItem({ Text(strings.sortPriceDesc) }, { vm.setSort(TourSort.PRICE_DESC); sortOpen = false })
                DropdownMenuItem({ Text(strings.sortRating) }, { vm.setSort(TourSort.RATING); sortOpen = false })
            }
            IconButton(onClick = {
                vm.setViewMode(if (state.viewMode == TourViewMode.LIST) TourViewMode.GRID else TourViewMode.LIST)
            }) {
                Icon(
                    if (state.viewMode == TourViewMode.LIST) Icons.Outlined.GridView else Icons.Outlined.ViewList,
                    contentDescription = null
                )
            }
            TextButton(onClick = vm::clearFilters) { Text(strings.clearFilters) }
        }
        if (state.tours.isEmpty()) {
            EmptyState(strings.emptyTours)
        } else if (state.viewMode == TourViewMode.GRID) {
            LazyVerticalGrid(columns = GridCells.Fixed(2), contentPadding = PaddingValues(12.dp), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(state.tours, key = { it.id }) { tour ->
                    TourCard(tour, tour.id in state.favorites, { onTour(tour.id) }, { vm.toggleFavorite(tour.id) }, compact = true)
                }
            }
        } else {
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(state.tours, key = { it.id }) { tour ->
                    TourCard(tour, tour.id in state.favorites, { onTour(tour.id) }, { vm.toggleFavorite(tour.id) })
                }
            }
        }
    }

    if (filtersOpen) {
        ModalBottomSheet(onDismissRequest = { filtersOpen = false }, sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)) {
            Column(Modifier.padding(20.dp).fillMaxWidth()) {
                Text(strings.filters, style = androidx.compose.material3.MaterialTheme.typography.titleLarge)
                Text(strings.regions)
                CatalogData.regions.forEach { region ->
                    RegionChip(region, state.filter.regionId == region.id) {
                        vm.setRegion(if (state.filter.regionId == region.id) null else region.id)
                    }
                }
                Text(strings.categories)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    CatalogData.categories.take(4).forEach { category ->
                        CategoryItem(category, state.filter.categoryId == category.id) {
                            vm.setCategory(if (state.filter.categoryId == category.id) null else category.id)
                        }
                    }
                }
                Text("${strings.price}: ${state.filter.minPrice ?: 20000} - ${state.filter.maxPrice ?: 180000}")
                RangeSlider(
                    value = (state.filter.minPrice ?: 20000).toFloat()..(state.filter.maxPrice ?: 180000).toFloat(),
                    onValueChange = { vm.setPrice(it.start.toInt(), it.endInclusive.toInt()) },
                    valueRange = 20000f..180000f
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(4.5f, 4.7f, 4.8f, 4.9f).forEach { rating ->
                        FilterChip(selected = state.filter.minRating == rating, onClick = { vm.setRating(if (state.filter.minRating == rating) null else rating) }, label = { Text("$rating+") })
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(1 to 1, 2 to 2, 3 to 3, 5 to 5).forEach { (min, max) ->
                        FilterChip(
                            selected = state.filter.minDuration == min && state.filter.maxDuration == max,
                            onClick = {
                                val selected = state.filter.minDuration == min
                                vm.setDuration(if (selected) null else min, if (selected) null else max)
                            },
                            label = { Text("$min ${strings.day}") }
                        )
                    }
                }
                Button(onClick = { filtersOpen = false }, modifier = Modifier.fillMaxWidth()) { Text(strings.apply) }
            }
        }
    }
}
