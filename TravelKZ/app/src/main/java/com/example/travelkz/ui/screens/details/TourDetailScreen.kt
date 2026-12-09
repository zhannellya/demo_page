package com.example.travelkz.ui.screens.details

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.travelkz.di.LocalAppContainer
import com.example.travelkz.ui.components.ErrorScreen
import com.example.travelkz.ui.components.FavoriteButton
import com.example.travelkz.ui.components.PriceText
import com.example.travelkz.ui.components.RatingBar
import com.example.travelkz.ui.components.ReviewCard
import com.example.travelkz.ui.components.SectionTitle
import com.example.travelkz.ui.components.TourCard
import com.example.travelkz.ui.components.TravelKZTopBar
import com.example.travelkz.ui.l10n.LocalAppLanguage
import com.example.travelkz.ui.l10n.LocalStrings
import com.example.travelkz.utils.Formatters
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TourDetailScreen(
    tourId: String,
    userId: String,
    onBack: () -> Unit,
    onBook: () -> Unit,
    onMap: () -> Unit,
    onChat: (String) -> Unit,
    onReviews: () -> Unit,
    onSimilar: (String) -> Unit
) {
    val strings = LocalStrings.current
    val language = LocalAppLanguage.current
    val container = LocalAppContainer.current
    val tour by container.tourRepository.observeTour(tourId).collectAsStateWithLifecycle(initialValue = container.tourRepository.getTour(tourId))
    val favorites by container.favoriteRepository.observe(userId).collectAsStateWithLifecycle(emptyList())
    val reviews by container.reviewRepository.observeForTour(tourId).collectAsStateWithLifecycle(emptyList())
    val scope = rememberCoroutineScope()
    val current = tour ?: return ErrorScreen(onRetry = onBack)
    val pager = rememberPagerState(pageCount = { current.images.size.coerceAtLeast(1) })
    val similar = container.tourRepository.similar(current)
    val isFav = favorites.any { it.tourId == current.id }

    Column(Modifier.fillMaxSize()) {
        TravelKZTopBar(title = current.name.of(language), onBack = onBack) {
            FavoriteButton(isFav, { scope.launch { container.favoriteRepository.toggle(userId, current.id) } })
        }
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            Box {
                HorizontalPager(pager, Modifier.fillMaxWidth().height(260.dp)) { page ->
                    AsyncImage(
                        model = current.images[page].url,
                        contentDescription = strings.gallery,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Text("${pager.currentPage + 1}/${current.images.size}", modifier = Modifier.align(Alignment.BottomEnd).padding(12.dp), color = MaterialTheme.colorScheme.onPrimary)
            }
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(current.name.of(language), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                RatingBar(current.rating, current.reviewCount)
                Text("${strings.location}: ${current.locationName.of(language)}")
                OutlinedButton(onClick = onMap, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp)) { Text(strings.showOnMap) }
                PriceText(current.pricePerPerson)
                Text("${strings.duration}: ${Formatters.duration(current.durationDays, language)}")
                Text("${strings.participants}: ${current.availableSpots} / ${current.maxGroupSize}")
                Text("${strings.spotsLeft}: ${current.availableSpots}")
                Text(strings.fullDescription, fontWeight = FontWeight.Bold)
                Text(current.description.of(language))
                Text(strings.program, fontWeight = FontWeight.Bold)
                current.program.forEach { day ->
                    Text("${strings.dailyRoute} ${day.day}: ${day.title.of(language)}", fontWeight = FontWeight.SemiBold)
                    Text(day.description.of(language))
                }
                Text(strings.included, fontWeight = FontWeight.Bold)
                current.included.forEach { Text("• ${it.of(language)}") }
                Text(strings.excluded, fontWeight = FontWeight.Bold)
                current.excluded.forEach { Text("• ${it.of(language)}") }
                Text(strings.packingList, fontWeight = FontWeight.Bold)
                current.packingList.forEach { Text("• ${it.of(language)}") }
                Text(strings.safety, fontWeight = FontWeight.Bold)
                current.safetyRules.forEach { Text("• ${it.of(language)}") }
                Text(strings.organizer, fontWeight = FontWeight.Bold)
                Text(current.organizer.name)
                Text("${strings.contactPhone}: ${current.organizer.phone}")
                Text(current.organizer.about.of(language))
                Text("${strings.availableDates}: ${current.availableDates.joinToString { Formatters.isoToDisplay(it) }}")
            }
            SectionTitle(strings.reviews, strings.seeAll, onReviews)
            Column(Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                reviews.take(3).forEach { ReviewCard(it) }
            }
            SectionTitle(strings.similarTours)
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                similar.forEach { item ->
                    TourCard(item, favorites.any { it.tourId == item.id }, { onSimilar(item.id) }, {
                        scope.launch { container.favoriteRepository.toggle(userId, item.id) }
                    })
                }
            }
            Spacer(Modifier.height(80.dp))
        }
        Row(Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
                onClick = {
                    scope.launch {
                        val chat = container.chatRepository.openChat(userId, current.organizer, current.id)
                        onChat(chat.id)
                    }
                },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(16.dp)
            ) { Text(strings.writeChat) }
            Button(onClick = onBook, modifier = Modifier.weight(1f), shape = RoundedCornerShape(16.dp)) { Text(strings.bookNow) }
        }
    }
}
