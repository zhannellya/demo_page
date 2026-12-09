package com.example.travelkz.ui.screens.search

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.travelkz.di.LocalAppContainer
import com.example.travelkz.ui.components.EmptyState
import com.example.travelkz.ui.components.TourCard
import com.example.travelkz.ui.components.TravelKZSearchBar
import com.example.travelkz.ui.components.TravelKZTopBar
import com.example.travelkz.ui.l10n.LocalStrings
import com.example.travelkz.utils.TourFilter
import com.example.travelkz.utils.TourFilterState
import kotlinx.coroutines.launch

@Composable
fun SearchScreen(userId: String, onBack: () -> Unit, onTour: (String) -> Unit) {
    val strings = LocalStrings.current
    val container = LocalAppContainer.current
    val tours by container.tourRepository.observeTours().collectAsStateWithLifecycle(emptyList())
    val favorites by container.favoriteRepository.observe(userId).collectAsStateWithLifecycle(emptyList())
    var query by remember { mutableStateOf("") }
    val results = remember(tours, query) { TourFilter.apply(tours, TourFilterState(query = query)) }
    val scope = rememberCoroutineScope()
    Column(Modifier.fillMaxSize()) {
        TravelKZTopBar(strings.search, onBack)
        TravelKZSearchBar(query, { query = it })
        if (results.isEmpty()) EmptyState(strings.emptySearch)
        else LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(results, key = { it.id }) { tour ->
                TourCard(
                    tour,
                    favorites.any { it.tourId == tour.id },
                    { onTour(tour.id) },
                    { scope.launch { container.favoriteRepository.toggle(userId, tour.id) } }
                )
            }
        }
    }
}
