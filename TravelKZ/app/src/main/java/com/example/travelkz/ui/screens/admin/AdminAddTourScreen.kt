package com.example.travelkz.ui.screens.admin

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.travelkz.data.demo.CatalogData
import com.example.travelkz.data.demo.Organizers
import com.example.travelkz.di.LocalAppContainer
import com.example.travelkz.domain.model.LocalizedText
import com.example.travelkz.domain.model.Tour
import com.example.travelkz.domain.model.TourDay
import com.example.travelkz.domain.model.TourImage
import com.example.travelkz.ui.components.TravelKZTopBar
import com.example.travelkz.ui.l10n.LocalAppLanguage
import com.example.travelkz.ui.l10n.LocalStrings
import com.example.travelkz.utils.BookingDates
import com.example.travelkz.utils.Formatters
import com.example.travelkz.utils.ImageStore
import kotlinx.coroutines.launch
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AdminAddTourScreen(onBack: () -> Unit, onSaved: () -> Unit) {
    val strings = LocalStrings.current
    val language = LocalAppLanguage.current
    val container = LocalAppContainer.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("50000") }
    var days by remember { mutableStateOf("2") }
    var spots by remember { mutableStateOf("12") }
    var lat by remember { mutableStateOf("43.2389") }
    var lng by remember { mutableStateOf("76.8897") }
    var regionId by remember { mutableStateOf(CatalogData.regions.first().id) }
    var categoryId by remember { mutableStateOf(CatalogData.categories.first().id) }
    val photos = remember { mutableStateListOf<String>() }
    val dates = remember { mutableStateListOf<String>() }
    var error by remember { mutableStateOf<String?>(null) }
    var showPicker by remember { mutableStateOf(false) }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let { photos.add(ImageStore.persist(context, it)) }
    }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        TravelKZTopBar(strings.addTour, onBack)
        OutlinedTextField(name, { name = it }, label = { Text(strings.fullName) }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(description, { description = it }, label = { Text(strings.fullDescription) }, modifier = Modifier.fillMaxWidth(), minLines = 3)
        OutlinedTextField(price, { price = it.filter { ch -> ch.isDigit() } }, label = { Text(strings.price) }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(days, { days = it.filter { ch -> ch.isDigit() } }, label = { Text(strings.daysCountLabel) }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(spots, { spots = it.filter { ch -> ch.isDigit() } }, label = { Text(strings.spotsLeft) }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(lat, { lat = it }, label = { Text(strings.latitudeLabel) }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(lng, { lng = it }, label = { Text(strings.longitudeLabel) }, modifier = Modifier.fillMaxWidth())
        Text(strings.regions, style = MaterialTheme.typography.titleSmall)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CatalogData.regions.forEach { region ->
                FilterChip(selected = region.id == regionId, onClick = { regionId = region.id }, label = { Text(region.name.of(language)) })
            }
        }
        Text(strings.categories, style = MaterialTheme.typography.titleSmall)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CatalogData.categories.forEach { category ->
                FilterChip(selected = category.id == categoryId, onClick = { categoryId = category.id }, label = { Text(category.name.of(language)) })
            }
        }
        Text(strings.gallery)
        OutlinedButton(onClick = { picker.launch("image/*") }, modifier = Modifier.fillMaxWidth()) { Text(strings.addImage) }
        photos.forEach { url ->
            AsyncImage(url, contentDescription = null, modifier = Modifier.fillMaxWidth().height(140.dp).clip(RoundedCornerShape(12.dp)), contentScale = ContentScale.Crop)
        }
        Text(strings.availableDates)
        Text(strings.dateUntil2027, color = MaterialTheme.colorScheme.onSurfaceVariant)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            dates.forEach { date ->
                FilterChip(selected = true, onClick = { dates.remove(date) }, label = { Text(Formatters.isoToDisplay(date)) })
            }
        }
        OutlinedButton(onClick = { showPicker = true }, modifier = Modifier.fillMaxWidth()) { Text(strings.pickCalendarDate) }
        if (showPicker) {
            val pickerState = rememberDatePickerState(
                initialSelectedDateMillis = BookingDates.todayMillis(),
                yearRange = IntRange(2026, 2027),
                selectableDates = object : SelectableDates {
                    override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                        return utcTimeMillis >= BookingDates.todayMillis() && utcTimeMillis <= BookingDates.maxMillis()
                    }
                }
            )
            DatePickerDialog(
                onDismissRequest = { showPicker = false },
                confirmButton = {
                    TextButton(onClick = {
                        pickerState.selectedDateMillis?.let { millis ->
                            val iso = BookingDates.millisToIso(millis)
                            if (iso !in dates) dates.add(iso)
                            dates.sort()
                        }
                        showPicker = false
                    }) { Text(strings.confirm) }
                },
                dismissButton = { TextButton(onClick = { showPicker = false }) { Text(strings.cancel) } }
            ) { DatePicker(state = pickerState) }
        }
        error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        Button(
            onClick = {
                if (name.isBlank() || description.isBlank() || price.isBlank() || dates.isEmpty()) {
                    error = strings.emptyField
                    return@Button
                }
                val id = UUID.randomUUID().toString()
                val localized = LocalizedText(name, name, name)
                val images = (photos.ifEmpty { listOf("https://images.unsplash.com/photo-1469474968028-56623f02e42e?auto=format&fit=crop&w=1400&q=80") })
                    .mapIndexed { index, url -> TourImage("$id-img-$index", id, url) }
                val tour = Tour(
                    id = id,
                    name = localized,
                    regionId = regionId,
                    categoryId = categoryId,
                    durationDays = days.toIntOrNull() ?: 1,
                    pricePerPerson = price.toIntOrNull() ?: 0,
                    rating = 5f,
                    reviewCount = 0,
                    images = images,
                    description = LocalizedText(description, description, description),
                    latitude = lat.toDoubleOrNull() ?: 43.24,
                    longitude = lng.toDoubleOrNull() ?: 76.89,
                    locationName = CatalogData.regions.first { it.id == regionId }.name,
                    program = listOf(
                        TourDay(1, localized, LocalizedText(description, description, description))
                    ),
                    included = listOf(LocalizedText("Гид", "Гид", "Guide")),
                    excluded = listOf(LocalizedText("Жеке шығындар", "Личные расходы", "Personal expenses")),
                    packingList = listOf(LocalizedText("Жайлы аяқ киім", "Удобная обувь", "Comfortable shoes")),
                    safetyRules = listOf(LocalizedText("Гидтен қалмаңыз", "Не отставайте от гида", "Stay with the guide")),
                    organizer = Organizers.nomad,
                    availableSpots = spots.toIntOrNull() ?: 10,
                    availableDates = dates.toList(),
                    maxGroupSize = (spots.toIntOrNull() ?: 10) + 4,
                    isPopular = false,
                    isSpecialOffer = false
                )
                scope.launch {
                    container.tourRepository.addTour(tour)
                    onSaved()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) { Text(strings.saveTour) }
    }
}
