package com.example.rebuildkz.ui.search

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.rebuildkz.domain.model.ListingCondition
import com.example.rebuildkz.ui.material.MaterialCard
import com.example.rebuildkz.ui.material.categoryName
import com.example.rebuildkz.ui.material.cityName
import com.example.rebuildkz.util.Labels

@Composable
fun SearchScreen(
    viewModel: SearchViewModel,
    showFilters: Boolean,
    onOpenFilters: () -> Unit,
    onCloseFilters: () -> Unit,
    onOpenMaterial: (Long) -> Unit
) {
    val filters by viewModel.filters.collectAsStateWithLifecycle()
    val results by viewModel.results.collectAsStateWithLifecycle()
    val categories by viewModel.categories.collectAsStateWithLifecycle()
    val cities by viewModel.cities.collectAsStateWithLifecycle()
    val favs by viewModel.favoriteIds.collectAsStateWithLifecycle()

    Column(Modifier.fillMaxSize()) {
        Text("Іздеу", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(16.dp))
        OutlinedTextField(
            value = filters.query,
            onValueChange = viewModel::setQuery,
            label = { Text("Материал іздеу") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )
        Row(Modifier.padding(horizontal = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = showFilters, onClick = { if (showFilters) onCloseFilters() else onOpenFilters() }, label = { Text("Сүзгілер") })
            FilterChip(
                selected = filters.isFree == true,
                onClick = { viewModel.setFree(if (filters.isFree == true) null else true) },
                label = { Text("Тегін") }
            )
            FilterChip(
                selected = filters.isFree == false,
                onClick = { viewModel.setFree(if (filters.isFree == false) null else false) },
                label = { Text("Сатылады") }
            )
        }
        if (showFilters) {
            FilterPanel(viewModel = viewModel, onApply = onCloseFilters)
        }
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(results, key = { it.id }) { material ->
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FilterPanel(viewModel: SearchViewModel, onApply: () -> Unit) {
    val filters by viewModel.filters.collectAsStateWithLifecycle()
    val categories by viewModel.categories.collectAsStateWithLifecycle()
    val cities by viewModel.cities.collectAsStateWithLifecycle()
    var min by remember(filters.minPrice) { mutableStateOf(filters.minPrice?.toInt()?.toString().orEmpty()) }
    var max by remember(filters.maxPrice) { mutableStateOf(filters.maxPrice?.toInt()?.toString().orEmpty()) }
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SimpleDropdown(
            label = "Қала",
            options = listOf(0L to "Барлығы") + cities.map { it.id to it.nameKk },
            selected = filters.cityId ?: 0L,
            onSelect = { viewModel.setCity(it.takeIf { id -> id != 0L }) }
        )
        SimpleDropdown(
            label = "Санат",
            options = listOf(0L to "Барлығы") + categories.map { it.id to it.nameKk },
            selected = filters.categoryId ?: 0L,
            onSelect = { viewModel.setCategory(it.takeIf { id -> id != 0L }) }
        )
        SimpleDropdown(
            label = "Күйі",
            options = listOf(
                0L to "Барлығы",
                1L to Labels.condition(ListingCondition.NEW),
                2L to Labels.condition(ListingCondition.USED),
                3L to Labels.condition(ListingCondition.GOOD)
            ),
            selected = when (filters.condition) {
                ListingCondition.NEW -> 1L
                ListingCondition.USED -> 2L
                ListingCondition.GOOD -> 3L
                null -> 0L
            },
            onSelect = {
                viewModel.setCondition(
                    when (it) {
                        1L -> ListingCondition.NEW
                        2L -> ListingCondition.USED
                        3L -> ListingCondition.GOOD
                        else -> null
                    }
                )
            }
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(min, { min = it }, label = { Text("Мин баға") }, modifier = Modifier.weight(1f))
            OutlinedTextField(max, { max = it }, label = { Text("Макс баға") }, modifier = Modifier.weight(1f))
        }
        Row {
            Button(onClick = {
                viewModel.setPrice(min.toDoubleOrNull(), max.toDoubleOrNull())
                onApply()
            }) { Text("Қолдану") }
            TextButton(onClick = {
                min = ""; max = ""
                viewModel.clearFilters()
            }) { Text("Тазалау") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleDropdown(
    label: String,
    options: List<Pair<Long, String>>,
    selected: Long,
    onSelect: (Long) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val text = options.firstOrNull { it.first == selected }?.second ?: label
    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
        OutlinedTextField(
            value = text,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { (id, name) ->
                DropdownMenuItem(text = { Text(name) }, onClick = {
                    onSelect(id)
                    expanded = false
                })
            }
        }
    }
}
