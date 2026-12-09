package com.example.rebuildkz.ui.material

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.rebuildkz.domain.model.ListingCondition
import com.example.rebuildkz.domain.model.ListingDraft
import com.example.rebuildkz.ui.search.SimpleDropdown
import com.example.rebuildkz.util.Constants
import com.example.rebuildkz.util.Labels

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AddEditMaterialScreen(
    materialId: Long?,
    viewModel: MaterialViewModel,
    onSaved: () -> Unit
) {
    LaunchedEffect(materialId) { viewModel.load(materialId ?: 0L) }
    val existing by viewModel.material.collectAsStateWithLifecycle()
    val categories by viewModel.categories.collectAsStateWithLifecycle()
    val cities by viewModel.cities.collectAsStateWithLifecycle()
    val message by viewModel.message.collectAsStateWithLifecycle()
    val user by viewModel.user.collectAsStateWithLifecycle()

    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var categoryId by remember { mutableStateOf(0L) }
    var quantity by remember { mutableStateOf("") }
    var unit by remember { mutableStateOf("дана") }
    var condition by remember { mutableStateOf(ListingCondition.USED) }
    var price by remember { mutableStateOf("") }
    var isFree by remember { mutableStateOf(false) }
    var cityId by remember { mutableStateOf(0L) }
    var address by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var photos by remember { mutableStateOf(listOf<String>()) }
    var filled by remember { mutableStateOf(false) }

    LaunchedEffect(existing, materialId, user) {
        if (!filled && materialId != null && existing != null && existing?.id == materialId) {
            val m = existing!!
            title = m.title
            description = m.description
            categoryId = m.categoryId
            quantity = m.quantity.toString()
            unit = m.unit
            condition = m.condition
            price = if (m.isFree) "" else m.price.toString()
            isFree = m.isFree
            cityId = m.cityId
            address = m.address
            phone = m.phone
            photos = m.photos
            filled = true
        } else if (!filled && materialId == null && user != null) {
            phone = user!!.phone
            filled = true
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(if (materialId == null) "Хабарлама қосу" else "Өңдеу", style = MaterialTheme.typography.headlineMedium)
        if (user?.isBlocked == true) {
            Text("Бұғатталған пайдаланушы хабарлама қоса алмайды", color = MaterialTheme.colorScheme.error)
        }
        OutlinedTextField(title, { title = it }, label = { Text("Тақырып") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(description, { description = it }, label = { Text("Сипаттама") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
        SimpleDropdown(
            "Санат",
            categories.map { it.id to it.nameKk },
            categoryId,
            onSelect = { categoryId = it }
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                quantity,
                { quantity = it },
                label = { Text("Саны") },
                modifier = Modifier.weight(1f),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )
            SimpleDropdown(
                "Өлшем",
                Constants.UNITS.mapIndexed { i, u -> i.toLong() to u },
                Constants.UNITS.indexOf(unit).coerceAtLeast(0).toLong(),
                onSelect = { unit = Constants.UNITS[it.toInt()] }
            )
        }
        SimpleDropdown(
            "Күйі",
            ListingCondition.entries.mapIndexed { i, c -> i.toLong() to Labels.condition(c) },
            ListingCondition.entries.indexOf(condition).toLong(),
            onSelect = { condition = ListingCondition.entries[it.toInt()] }
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Тегін", modifier = Modifier.weight(1f))
            Switch(checked = isFree, onCheckedChange = { isFree = it })
        }
        if (!isFree) {
            OutlinedTextField(
                price,
                { price = it },
                label = { Text("Баға, ₸") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )
        }
        SimpleDropdown("Қала", cities.map { it.id to it.nameKk }, cityId, onSelect = { cityId = it })
        OutlinedTextField(address, { address = it }, label = { Text("Мекенжай") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(phone, { phone = it }, label = { Text("Телефон") }, modifier = Modifier.fillMaxWidth())
        Text("Фотолар (бірнешеуін таңдаңыз)")
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Constants.PHOTO_KEYS.forEach { key ->
                val selected = key in photos
                FilterChip(
                    selected = selected,
                    onClick = {
                        photos = if (selected) photos - key else photos + key
                    },
                    label = { Text(Constants.PHOTO_LABELS[key] ?: key) }
                )
            }
        }
        message?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        Button(
            onClick = {
                val draft = ListingDraft(
                    title = title,
                    description = description,
                    categoryId = categoryId.takeIf { it > 0 },
                    quantity = quantity,
                    unit = unit,
                    condition = condition,
                    price = price,
                    isFree = isFree,
                    cityId = cityId.takeIf { it > 0 },
                    address = address,
                    phone = phone,
                    photos = photos
                )
                viewModel.save(draft, existing?.takeIf { materialId != null }) { id ->
                    if (id != null) onSaved()
                }
            },
            enabled = user?.isBlocked != true,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Сақтау") }
    }
}
