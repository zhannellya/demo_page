package com.example.rebuildkz.ui.favorites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.rebuildkz.ui.material.MaterialCard
import com.example.rebuildkz.ui.material.categoryName
import com.example.rebuildkz.ui.material.cityName

@Composable
fun FavoritesScreen(viewModel: FavoritesViewModel, onOpenMaterial: (Long) -> Unit) {
    val materials by viewModel.materials.collectAsStateWithLifecycle()
    val categories by viewModel.categories.collectAsStateWithLifecycle()
    val cities by viewModel.cities.collectAsStateWithLifecycle()
    val favs by viewModel.favoriteIds.collectAsStateWithLifecycle()
    Column(Modifier.fillMaxSize()) {
        Text("Таңдаулы", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(16.dp))
        if (materials.isEmpty()) {
            Text("Таңдаулы хабарлама жоқ", modifier = Modifier.padding(16.dp))
        }
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(materials, key = { it.id }) { material ->
                MaterialCard(
                    material = material,
                    categoryName = categoryName(material.categoryId, categories),
                    cityName = cityName(material.cityId, cities),
                    isFavorite = material.id in favs,
                    onClick = { onOpenMaterial(material.id) },
                    onFavorite = { viewModel.toggle(material.id) }
                )
            }
        }
    }
}
