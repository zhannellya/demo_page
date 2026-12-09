package com.example.travelkz.ui.screens.map

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.MyLocation
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.travelkz.BuildConfig
import com.example.travelkz.di.LocalAppContainer
import com.example.travelkz.domain.model.AppLanguage
import com.example.travelkz.domain.model.Tour
import com.example.travelkz.ui.components.PriceText
import com.example.travelkz.ui.components.TravelKZTopBar
import com.example.travelkz.ui.l10n.LocalAppLanguage
import com.example.travelkz.ui.l10n.LocalStrings
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

@Composable
fun MapScreen(focusTourId: String?, onBack: () -> Unit, onTour: (String) -> Unit) {
    val strings = LocalStrings.current
    val language = LocalAppLanguage.current
    val container = LocalAppContainer.current
    val tours by container.tourRepository.observeTours().collectAsStateWithLifecycle(emptyList())
    var selected by remember(tours, focusTourId) {
        mutableStateOf(tours.firstOrNull { it.id == focusTourId } ?: tours.firstOrNull())
    }
    val mapsEnabled = BuildConfig.MAPS_API_KEY.isNotBlank() && BuildConfig.MAPS_API_KEY != "DEMO_MAPS_KEY"
    Column(Modifier.fillMaxSize()) {
        TravelKZTopBar(if (mapsEnabled) strings.map else strings.demoMap, onBack)
        Box(Modifier.weight(1f).fillMaxWidth()) {
            if (mapsEnabled) {
                LiveGoogleMap(tours, selected) { selected = it }
            } else {
                DemoPlaces(tours, selected, language) { selected = it }
            }
        }
        selected?.let { PlaceCard(it, language, onTour) }
    }
}

@Composable
private fun LiveGoogleMap(tours: List<Tour>, selected: Tour?, onSelect: (Tour) -> Unit) {
    val strings = LocalStrings.current
    val start = selected?.let { LatLng(it.latitude, it.longitude) } ?: LatLng(48.0, 67.0)
    val camera = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(start, 5.2f)
    }
    Box(Modifier.fillMaxSize()) {
        GoogleMap(modifier = Modifier.fillMaxSize(), cameraPositionState = camera) {
            tours.forEach { tour ->
                Marker(
                    state = MarkerState(LatLng(tour.latitude, tour.longitude)),
                    title = tour.name.kk,
                    snippet = tour.locationName.kk,
                    onClick = {
                        onSelect(tour)
                        false
                    }
                )
            }
        }
        FloatingActionButton(
            onClick = { camera.position = CameraPosition.fromLatLngZoom(LatLng(51.128, 71.430), 6f) },
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
        ) { Icon(Icons.Outlined.MyLocation, contentDescription = strings.currentLocation) }
    }
}

@Composable
private fun DemoPlaces(
    tours: List<Tour>,
    selected: Tour?,
    language: AppLanguage,
    onSelect: (Tour) -> Unit
) {
    val strings = LocalStrings.current
    Column(Modifier.fillMaxSize()) {
        Text(strings.demoMapHint, modifier = Modifier.padding(16.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(tours, key = { it.id }) { tour ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).clickable { onSelect(tour) },
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text(tour.name.of(language), style = MaterialTheme.typography.titleMedium)
                        Text("${strings.coordinates}: ${tour.latitude}, ${tour.longitude}")
                        if (selected?.id == tour.id) {
                            Text(strings.showOnMap, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PlaceCard(tour: Tour, language: AppLanguage, onTour: (String) -> Unit) {
    val strings = LocalStrings.current
    val context = LocalContext.current
    Card(Modifier.fillMaxWidth().padding(12.dp), shape = RoundedCornerShape(20.dp)) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(tour.name.of(language), style = MaterialTheme.typography.titleMedium)
            Text(tour.locationName.of(language))
            PriceText(tour.pricePerPerson)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { onTour(tour.id) }, shape = RoundedCornerShape(14.dp)) { Text(strings.details) }
                Button(
                    onClick = {
                        val uri = Uri.parse("https://www.google.com/maps/dir/?api=1&destination=${tour.latitude},${tour.longitude}")
                        context.startActivity(Intent(Intent.ACTION_VIEW, uri).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                    },
                    shape = RoundedCornerShape(14.dp)
                ) { Text(strings.openInMaps) }
            }
        }
    }
}
