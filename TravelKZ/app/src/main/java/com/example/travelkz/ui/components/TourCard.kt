package com.example.travelkz.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.travelkz.data.demo.CatalogData
import com.example.travelkz.domain.model.Tour
import com.example.travelkz.ui.l10n.LocalAppLanguage
import com.example.travelkz.ui.l10n.LocalStrings
import com.example.travelkz.utils.Formatters

@Composable
fun TourCard(
    tour: Tour,
    isFavorite: Boolean,
    onOpen: () -> Unit,
    onFavorite: () -> Unit,
    compact: Boolean = false
) {
    val language = LocalAppLanguage.current
    val strings = LocalStrings.current
    val region = CatalogData.regions.firstOrNull { it.id == tour.regionId }?.name?.of(language).orEmpty()
    val width = if (compact) 220.dp else 0.dp
    Card(
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .then(if (compact) Modifier.width(width) else Modifier.fillMaxWidth())
            .clickable(onClick = onOpen)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(if (compact) 150.dp else 190.dp)
            ) {
                AsyncImage(
                    model = tour.coverImage,
                    contentDescription = tour.name.of(language),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    Modifier.fillMaxSize().background(
                        Brush.verticalGradient(listOf(Color.Transparent, Color(0x99000000)))
                    )
                )
                Box(Modifier.align(Alignment.TopEnd).padding(6.dp)) {
                    FavoriteButton(isFavorite, onFavorite, onImage = true)
                }
                Column(Modifier.align(Alignment.BottomStart).padding(12.dp)) {
                    Text(tour.name.of(language), color = Color.White, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text(region, color = Color.White.copy(alpha = 0.9f), fontSize = 12.sp)
                }
            }
            Column(Modifier.padding(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RatingBar(tour.rating, tour.reviewCount, Modifier.weight(1f))
                    Text(Formatters.duration(tour.durationDays, language), fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    PriceText(tour.pricePerPerson, Modifier.weight(1f))
                    if (!compact) {
                        Button(onClick = onOpen, shape = RoundedCornerShape(14.dp)) {
                            Text(strings.details)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DestinationMiniCard(
    tour: Tour,
    isFavorite: Boolean,
    onOpen: () -> Unit,
    onFavorite: () -> Unit
) {
    val language = LocalAppLanguage.current
    Card(
        shape = RoundedCornerShape(22.dp),
        modifier = Modifier.width(168.dp).height(210.dp).clickable(onClick = onOpen)
    ) {
        Box {
            AsyncImage(
                model = tour.coverImage,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                Modifier.fillMaxSize().background(
                    Brush.verticalGradient(listOf(Color.Transparent, Color(0xB3000000)))
                )
            )
            Box(Modifier.align(Alignment.TopEnd).padding(4.dp)) {
                FavoriteButton(isFavorite, onFavorite, onImage = true)
            }
            Column(Modifier.align(Alignment.BottomStart).padding(12.dp)) {
                Text(tour.name.of(language), color = Color.White, fontWeight = FontWeight.Bold, maxLines = 1)
                Text(
                    CatalogData.regions.firstOrNull { it.id == tour.regionId }?.name?.of(language).orEmpty(),
                    color = Color.White.copy(alpha = 0.85f),
                    fontSize = 12.sp
                )
                PriceText(tour.pricePerPerson)
            }
        }
    }
}

@Composable
fun NetworkImage(url: String, modifier: Modifier = Modifier, contentDescription: String? = null) {
    AsyncImage(
        model = url,
        contentDescription = contentDescription,
        contentScale = ContentScale.Crop,
        modifier = modifier.clip(RoundedCornerShape(18.dp))
    )
}
