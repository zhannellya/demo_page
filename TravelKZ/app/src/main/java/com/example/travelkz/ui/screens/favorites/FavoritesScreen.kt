package com.example.travelkz.ui.screens.favorites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.travelkz.di.LocalAppContainer
import com.example.travelkz.ui.components.EmptyState
import com.example.travelkz.ui.components.TourCard
import com.example.travelkz.ui.components.TravelKZTopBar
import com.example.travelkz.ui.l10n.LocalStrings
import kotlinx.coroutines.launch

@Composable
fun FavoritesScreen(userId: String, onTour: (String) -> Unit) {
    val strings = LocalStrings.current
    val container = LocalAppContainer.current
    val tours by container.tourRepository.observeTours().collectAsStateWithLifecycle(emptyList())
    val favorites by container.favoriteRepository.observe(userId).collectAsStateWithLifecycle(emptyList())
    val favoriteTours = remember(tours, favorites) {
        val ids = favorites.map { it.tourId }.toSet()
        tours.filter { it.id in ids }
    }
    val scope = rememberCoroutineScope()
    Column(Modifier.fillMaxSize()) {
        TravelKZTopBar(strings.favorites)
        if (favoriteTours.isEmpty()) {
            EmptyState(strings.emptyFavorites, strings.favoritePlaces)
        } else {
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(favoriteTours, key = { it.id }) { tour ->
                    TourCard(tour, true, { onTour(tour.id) }, {
                        scope.launch { container.favoriteRepository.toggle(userId, tour.id) }
                    })
                }
            }
        }
    }
}
