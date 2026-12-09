package com.example.travelkz.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.travelkz.data.demo.CatalogData
import com.example.travelkz.di.LocalAppContainer
import com.example.travelkz.domain.model.User
import com.example.travelkz.ui.components.CategoryItem
import com.example.travelkz.ui.components.DestinationMiniCard
import com.example.travelkz.ui.components.NotificationBell
import com.example.travelkz.ui.components.RegionChip
import com.example.travelkz.ui.components.SectionTitle
import com.example.travelkz.ui.components.TourCard
import com.example.travelkz.ui.components.TravelKZSearchBar
import com.example.travelkz.ui.l10n.LocalStrings
import com.example.travelkz.ui.theme.TealPrimary
import com.example.travelkz.ui.theme.White
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    user: User?,
    onSearch: () -> Unit,
    onNotifications: () -> Unit,
    onTours: () -> Unit,
    onTour: (String) -> Unit,
    onCategory: (String) -> Unit,
    onRegion: (String) -> Unit,
    onMap: () -> Unit
) {
    val strings = LocalStrings.current
    val container = LocalAppContainer.current
    val tours by container.tourRepository.observeTours().collectAsStateWithLifecycle(emptyList())
    val favorites by container.favoriteRepository.observe(user?.id.orEmpty())
        .collectAsStateWithLifecycle(emptyList())
    val favoriteIds = remember(favorites) { favorites.map { it.tourId }.toSet() }
    val scope = rememberCoroutineScope()
    val popular = tours.filter { it.isPopular }
    val recommended = tours.sortedByDescending { it.rating }.take(6)
    val offers = tours.filter { it.isSpecialOffer }
    LaunchedEffect(user?.id) {
        user?.id?.let { container.bookingRepository.seedCompletedIfNeeded(it) }
    }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onMap) { Icon(Icons.Outlined.Menu, contentDescription = null) }
            Column(Modifier.weight(1f)) {
                Text(strings.appName, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("${strings.hello}, ${user?.fullName ?: ""}", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            NotificationBell(onNotifications)
        }

        Box(
            Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
                .height(230.dp)
                .clip(RoundedCornerShape(28.dp))
        ) {
            AsyncImage(
                model = "https://images.unsplash.com/photo-1469474968028-56623f02e42e?auto=format&fit=crop&w=1400&q=80",
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                Modifier.fillMaxSize().background(
                    Brush.verticalGradient(listOf(Color(0x66000000), Color(0x99000000)))
                )
            )
            Column(Modifier.align(Alignment.BottomStart).padding(18.dp)) {
                Text(strings.slogan, color = Color(0xFFB8E0E3), fontStyle = FontStyle.Italic)
                Text(strings.heroTitle, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 26.sp, lineHeight = 30.sp)
                Text(strings.heroSubtitle, color = Color.White.copy(alpha = 0.9f))
            }
        }

        Spacer(Modifier.height(14.dp))
        TravelKZSearchBar(value = "", onValueChange = {}, onClick = onSearch, modifier = Modifier.padding(horizontal = 16.dp))
        Spacer(Modifier.height(8.dp))

        SectionTitle(strings.regions)
        Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CatalogData.regions.forEach { region ->
                RegionChip(region, selected = false, onClick = { onRegion(region.id) })
            }
        }

        SectionTitle(strings.categories)
        Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 8.dp)) {
            CatalogData.categories.forEach { category ->
                CategoryItem(category, selected = false, onClick = { onCategory(category.id) })
            }
        }

        SectionTitle(strings.popularTours, strings.seeAll, onTours)
        LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(popular, key = { it.id }) { tour ->
                DestinationMiniCard(
                    tour = tour,
                    isFavorite = tour.id in favoriteIds,
                    onOpen = { onTour(tour.id) },
                    onFavorite = {
                        scope.launch { user?.id?.let { container.favoriteRepository.toggle(it, tour.id) } }
                    }
                )
            }
        }

        Spacer(Modifier.height(16.dp))
        Box(
            Modifier.padding(horizontal = 16.dp).fillMaxWidth().height(160.dp).clip(RoundedCornerShape(24.dp))
        ) {
            AsyncImage(
                model = "https://images.unsplash.com/photo-1500534314209-a25ddb2bd429?auto=format&fit=crop&w=1400&q=80",
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(Modifier.fillMaxSize().background(Color(0x660B4D56)))
            Column(Modifier.align(Alignment.CenterStart).padding(18.dp)) {
                Text(strings.summerOffer, color = White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text(strings.summerOfferBody, color = White.copy(alpha = 0.9f), modifier = Modifier.width(200.dp))
                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = onTours,
                    colors = ButtonDefaults.buttonColors(containerColor = White, contentColor = TealPrimary),
                    shape = RoundedCornerShape(20.dp)
                ) { Text(strings.bookNow) }
            }
        }

        SectionTitle(strings.recommendedPlaces, strings.seeAll, onTours)
        Column(Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            recommended.take(3).forEach { tour ->
                TourCard(
                    tour = tour,
                    isFavorite = tour.id in favoriteIds,
                    onOpen = { onTour(tour.id) },
                    onFavorite = { scope.launch { user?.id?.let { container.favoriteRepository.toggle(it, tour.id) } } }
                )
            }
        }

        SectionTitle(strings.specialOffers)
        LazyRow(contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(offers, key = { it.id }) { tour ->
                TourCard(
                    tour = tour,
                    isFavorite = tour.id in favoriteIds,
                    onOpen = { onTour(tour.id) },
                    onFavorite = { scope.launch { user?.id?.let { container.favoriteRepository.toggle(it, tour.id) } } },
                    compact = true
                )
            }
        }
        Spacer(Modifier.height(24.dp))
    }
}
