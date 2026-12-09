package com.example.rebuildkz.ui.material

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.rebuildkz.domain.model.Category
import com.example.rebuildkz.domain.model.City
import com.example.rebuildkz.domain.model.ListingStatus
import com.example.rebuildkz.domain.model.Material
import com.example.rebuildkz.ui.theme.FreeGreen
import com.example.rebuildkz.ui.theme.PendingBlue
import com.example.rebuildkz.ui.theme.RejectRed
import com.example.rebuildkz.ui.theme.SaleAmber
import com.example.rebuildkz.ui.theme.SoldGray
import com.example.rebuildkz.util.Labels

@Composable
fun StatusBadge(material: Material) {
    val (text, color) = when {
        material.status == ListingStatus.PENDING -> "Күтуде" to PendingBlue
        material.status == ListingStatus.REJECTED -> "Қабылданбады" to RejectRed
        material.status == ListingStatus.SOLD -> "Сатылды" to SoldGray
        material.status == ListingStatus.ARCHIVED -> "Мұрағат" to SoldGray
        material.isFree -> "Тегін" to FreeGreen
        else -> "Сатылады" to SaleAmber
    }
    Surface(color = color, shape = RoundedCornerShape(8.dp)) {
        Text(
            text = text,
            color = Color.White,
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun PhotoStrip(photos: List<String>, modifier: Modifier = Modifier) {
    val key = photos.firstOrNull() ?: "other"
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color(Labels.photoColor(key)))
            .height(110.dp)
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = photos.joinToString(" · ") { ConstantsLabel(it) }.ifBlank { "Фото" },
            color = Color.White,
            style = MaterialTheme.typography.titleMedium
        )
    }
}

private fun ConstantsLabel(key: String): String =
    com.example.rebuildkz.util.Constants.PHOTO_LABELS[key] ?: key

@Composable
fun MaterialCard(
    material: Material,
    categoryName: String,
    cityName: String,
    isFavorite: Boolean,
    onClick: () -> Unit,
    onFavorite: (() -> Unit)? = null
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(Modifier.padding(12.dp)) {
            PhotoStrip(material.photos)
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    material.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                if (onFavorite != null) {
                    IconButton(onClick = onFavorite, modifier = Modifier.size(36.dp)) {
                        Icon(
                            if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = "Таңдаулы",
                            tint = if (isFavorite) FreeGreen else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            Text(categoryName, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(cityName, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(6.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatusBadge(material)
                Text(Labels.price(material.price, material.isFree), style = MaterialTheme.typography.titleMedium)
                Text("${material.quantity} ${material.unit}", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

fun categoryName(id: Long, categories: List<Category>): String =
    categories.firstOrNull { it.id == id }?.nameKk ?: "Санат"

fun cityName(id: Long, cities: List<City>): String =
    cities.firstOrNull { it.id == id }?.nameKk ?: "Қала"
