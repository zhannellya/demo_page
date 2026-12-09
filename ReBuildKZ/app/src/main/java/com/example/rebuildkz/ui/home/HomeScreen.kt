package com.example.rebuildkz.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.rebuildkz.ui.material.MaterialCard
import com.example.rebuildkz.ui.material.categoryName
import com.example.rebuildkz.ui.material.cityName

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onOpenMaterial: (Long) -> Unit,
    onOpenCategory: (Long) -> Unit
) {
    val materials by viewModel.materials.collectAsStateWithLifecycle()
    val categories by viewModel.categories.collectAsStateWithLifecycle()
    val cities by viewModel.cities.collectAsStateWithLifecycle()
    val favs by viewModel.favoriteIds.collectAsStateWithLifecycle()
    var selectedCategory by remember { mutableStateOf<Long?>(null) }
    val visible = remember(materials, selectedCategory) {
        if (selectedCategory == null) materials else materials.filter { it.categoryId == selectedCategory }
    }
    Column(Modifier.fillMaxSize()) {
        Text(
            "Басты бет",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
        )
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                FilterChip(
                    selected = selectedCategory == null,
                    onClick = { selectedCategory = null },
                    label = { Text("Барлығы") }
                )
            }
            items(categories, key = { it.id }) { cat ->
                FilterChip(
                    selected = selectedCategory == cat.id,
                    onClick = {
                        selectedCategory = cat.id
                        onOpenCategory(cat.id)
                    },
                    label = { Text(cat.nameKk) }
                )
            }
        }
        if (visible.isEmpty()) {
            Text("Әзірге хабарлама жоқ", modifier = Modifier.padding(16.dp))
        }
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(visible, key = { it.id }) { material ->
                MaterialCard(
                    material = material,
                    categoryName = categoryName(material.categoryId, categories),
                    cityName = cityName(material.cityId, cities),
                    isFavorite = material.id in favs,
                    onClick = { onOpenMaterial(material.id) },
                    onFavorite = { viewModel.toggleFavorite(material.id) }
                )
            }
        }
    }
}

@Composable
fun CategoryListScreen(
    viewModel: HomeViewModel,
    categoryId: Long,
    onOpenMaterial: (Long) -> Unit
) {
    val materials by viewModel.materials.collectAsStateWithLifecycle()
    val categories by viewModel.categories.collectAsStateWithLifecycle()
    val cities by viewModel.cities.collectAsStateWithLifecycle()
    val favs by viewModel.favoriteIds.collectAsStateWithLifecycle()
    val name = categories.firstOrNull { it.id == categoryId }?.nameKk ?: "Санат"
    val visible = materials.filter { it.categoryId == categoryId }
    Column(Modifier.fillMaxSize()) {
        Text(name, style = MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(16.dp))
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(visible, key = { it.id }) { material ->
                MaterialCard(
                    material = material,
                    categoryName = categoryName(material.categoryId, categories),
                    cityName = cityName(material.cityId, cities),
                    isFavorite = material.id in favs,
                    onClick = { onOpenMaterial(material.id) },
                    onFavorite = { viewModel.toggleFavorite(material.id) }
                )
            }
        }
    }
}
