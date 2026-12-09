package com.example.travelkz.ui.components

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.FilterChip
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.travelkz.domain.model.AppLanguage
import com.example.travelkz.domain.model.Booking
import com.example.travelkz.domain.model.BookingStatus
import com.example.travelkz.domain.model.Category
import com.example.travelkz.domain.model.Region
import com.example.travelkz.domain.model.Review
import com.example.travelkz.ui.l10n.LocalAppLanguage
import com.example.travelkz.ui.l10n.LocalStrings
import com.example.travelkz.ui.theme.CategoryBlue
import com.example.travelkz.ui.theme.CategoryCoral
import com.example.travelkz.ui.theme.CategoryGold
import com.example.travelkz.ui.theme.CategoryGreen
import com.example.travelkz.ui.theme.CategoryOrange
import com.example.travelkz.ui.theme.CategoryPurple
import com.example.travelkz.ui.theme.CategorySky
import com.example.travelkz.ui.theme.CategoryTeal
import com.example.travelkz.ui.theme.Gold
import com.example.travelkz.utils.Formatters
import coil.compose.AsyncImage

@Composable
fun FavoriteButton(
    isFavorite: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    onImage: Boolean = false
) {
    IconButton(onClick = onClick, modifier = modifier.size(36.dp)) {
        Icon(
            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
            contentDescription = null,
            tint = if (isFavorite) Color(0xFFE53935) else if (onImage) Color.White else MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
fun RatingBar(rating: Float, reviews: Int? = null, modifier: Modifier = Modifier) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Filled.Star, contentDescription = null, tint = Gold, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(4.dp))
        Text(String.format("%.1f", rating), fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
        if (reviews != null) {
            Text(" ($reviews)", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
        }
    }
}

@Composable
fun StarPicker(value: Int, onChange: (Int) -> Unit) {
    Row {
        (1..5).forEach { star ->
            Icon(
                imageVector = if (star <= value) Icons.Filled.Star else Icons.Outlined.StarBorder,
                contentDescription = null,
                tint = Gold,
                modifier = Modifier.size(36.dp).clickable { onChange(star) }
            )
        }
    }
}

@Composable
fun PriceText(amount: Int, modifier: Modifier = Modifier) {
    val language = LocalAppLanguage.current
    Text(
        text = Formatters.price(amount, language),
        modifier = modifier,
        color = MaterialTheme.colorScheme.primary,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp
    )
}

@Composable
fun CategoryItem(category: Category, selected: Boolean, onClick: () -> Unit) {
    val language = LocalAppLanguage.current
    val color = categoryColor(category.id)
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable(onClick = onClick).padding(8.dp)) {
        Box(
            modifier = Modifier.size(58.dp).clip(RoundedCornerShape(18.dp)).background(if (selected) color else color.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            Text(categoryEmoji(category.id), fontSize = 22.sp)
        }
        Spacer(Modifier.height(6.dp))
        Text(category.name.of(language), fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun RegionChip(region: Region, selected: Boolean, onClick: () -> Unit) {
    val language = LocalAppLanguage.current
    FilterChip(selected = selected, onClick = onClick, label = { Text(region.name.of(language)) })
}

@Composable
fun ReviewCard(review: Review) {
    val language = LocalAppLanguage.current
    Surface(shape = RoundedCornerShape(18.dp), tonalElevation = 1.dp, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    model = review.userAvatar,
                    contentDescription = null,
                    modifier = Modifier.size(40.dp).clip(CircleShape)
                )
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(review.userName, fontWeight = FontWeight.SemiBold)
                    Text(Formatters.date(review.createdAt, language), fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                RatingBar(review.rating.toFloat())
            }
            Spacer(Modifier.height(8.dp))
            Text(review.text.of(language), style = MaterialTheme.typography.bodyMedium)
            if (review.photoUri.isNotBlank()) {
                Spacer(Modifier.height(8.dp))
                AsyncImage(
                    model = review.photoUri,
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth().height(140.dp).clip(RoundedCornerShape(12.dp))
                )
            }
        }
    }
}

@Composable
fun BookingCard(
    booking: Booking,
    tourTitle: String,
    onOpen: () -> Unit,
    onCancel: (() -> Unit)? = null,
    onChat: (() -> Unit)? = null
) {
    val strings = LocalStrings.current
    val language = LocalAppLanguage.current
    Surface(
        shape = RoundedCornerShape(20.dp),
        tonalElevation = 1.dp,
        modifier = Modifier.fillMaxWidth().clickable(onClick = onOpen)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(tourTitle, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                StatusChip(booking.status)
            }
            Spacer(Modifier.height(6.dp))
            Text("${strings.bookingNumber}: ${booking.bookingNumber}", color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text("${strings.startDate}: ${Formatters.isoToDisplay(booking.startDate)}")
            PriceText(booking.totalPrice)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 8.dp)) {
                if (onChat != null) {
                    androidx.compose.material3.OutlinedButton(onClick = onChat) { Text(strings.chatWithOrganizer) }
                }
                if (onCancel != null && booking.isActive) {
                    androidx.compose.material3.TextButton(onClick = onCancel) { Text(strings.cancelBooking) }
                }
            }
        }
    }
}

@Composable
fun StatusChip(status: BookingStatus) {
    val strings = LocalStrings.current
    val (label, color) = when (status) {
        BookingStatus.PENDING -> strings.statusPending to CategoryOrange
        BookingStatus.CONFIRMED -> strings.statusConfirmed to CategoryGreen
        BookingStatus.COMPLETED -> strings.statusCompleted to CategoryBlue
        BookingStatus.CANCELLED -> strings.statusCancelled to CategoryCoral
    }
    Surface(color = color.copy(alpha = 0.18f), shape = RoundedCornerShape(50)) {
        Text(label, modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp), color = color, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    }
}

fun categoryColor(id: String): Color = when (id) {
    Category.NATURE -> CategoryGreen
    Category.MOUNTAINS -> CategoryBlue
    Category.LAKES -> CategorySky
    Category.HISTORY -> CategoryGold
    Category.PARKS -> CategoryTeal
    Category.CITIES -> CategoryPurple
    Category.SACRED -> CategoryOrange
    else -> CategoryCoral
}

fun categoryEmoji(id: String): String = when (id) {
    Category.NATURE -> "🌿"
    Category.MOUNTAINS -> "⛰️"
    Category.LAKES -> "🌊"
    Category.HISTORY -> "🏛️"
    Category.PARKS -> "🏞️"
    Category.CITIES -> "🏙️"
    Category.SACRED -> "🕌"
    else -> "🏖️"
}

@Composable
fun SectionTitle(title: String, action: String? = null, onAction: (() -> Unit)? = null) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
        if (action != null && onAction != null) {
            Text(action, color = MaterialTheme.colorScheme.primary, modifier = Modifier.clickable(onClick = onAction), fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun IconCircle(icon: ImageVector, color: Color, onClick: () -> Unit) {
    Surface(shape = CircleShape, color = color.copy(alpha = 0.12f), modifier = Modifier.size(40.dp).clickable(onClick = onClick)) {
        Box(contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = null, tint = color)
        }
    }
}
