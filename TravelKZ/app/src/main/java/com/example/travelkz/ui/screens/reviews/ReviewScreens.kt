package com.example.travelkz.ui.screens.reviews

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.travelkz.di.LocalAppContainer
import com.example.travelkz.domain.model.User
import com.example.travelkz.ui.components.EmptyState
import com.example.travelkz.ui.components.ReviewCard
import com.example.travelkz.ui.components.StarPicker
import com.example.travelkz.ui.components.TravelKZTopBar
import com.example.travelkz.ui.l10n.LocalAppLanguage
import com.example.travelkz.ui.l10n.LocalStrings
import com.example.travelkz.utils.ImageStore
import kotlinx.coroutines.launch

@Composable
fun ReviewsScreen(tourId: String, user: User?, onBack: () -> Unit, onAdd: () -> Unit) {
    val strings = LocalStrings.current
    val container = LocalAppContainer.current
    val reviews by container.reviewRepository.observeForTour(tourId).collectAsStateWithLifecycle(emptyList())
    var canAdd by remember { mutableStateOf(false) }
    LaunchedEffect(user?.id, tourId) {
        canAdd = user != null
    }
    Column(Modifier.fillMaxSize()) {
        TravelKZTopBar(strings.reviews, onBack)
        if (canAdd) {
            Button(onClick = onAdd, modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp), shape = RoundedCornerShape(16.dp)) {
                Text(strings.addReview)
            }
        } else {
            Text(strings.reviewOnlyCompleted, modifier = Modifier.padding(16.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        if (reviews.isEmpty()) EmptyState(strings.reviews)
        else LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(reviews, key = { it.id }) { ReviewCard(it) }
        }
    }
}

@Composable
fun UserReviewsScreen(userId: String, onBack: () -> Unit) {
    val strings = LocalStrings.current
    val container = LocalAppContainer.current
    val reviews by container.reviewRepository.observeForUser(userId).collectAsStateWithLifecycle(emptyList())
    Column(Modifier.fillMaxSize()) {
        TravelKZTopBar(strings.myReviews, onBack)
        if (reviews.isEmpty()) EmptyState(strings.myReviews)
        else LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(reviews, key = { it.id }) { ReviewCard(it) }
        }
    }
}

@Composable
fun AddReviewScreen(tourId: String, user: User, onBack: () -> Unit) {
    val strings = LocalStrings.current
    val language = LocalAppLanguage.current
    val container = LocalAppContainer.current
    val context = LocalContext.current
    var rating by remember { mutableIntStateOf(5) }
    var text by remember { mutableStateOf("") }
    var photo by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let { photo = ImageStore.persist(context, it) }
    }
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        TravelKZTopBar(strings.addReview, onBack)
        Text(container.tourRepository.getTour(tourId)?.name?.of(language).orEmpty())
        StarPicker(rating) { rating = it }
        OutlinedTextField(text, { text = it }, label = { Text(strings.reviewHint) }, modifier = Modifier.fillMaxWidth(), minLines = 4)
        OutlinedButton(onClick = { picker.launch("image/*") }, modifier = Modifier.fillMaxWidth()) { Text(strings.pickPhoto) }
        if (photo.isNotBlank()) {
            Text(strings.photoAttached, color = MaterialTheme.colorScheme.primary)
            AsyncImage(
                model = photo,
                contentDescription = strings.gallery,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().height(180.dp).clip(RoundedCornerShape(16.dp))
            )
        }
        error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        Button(
            onClick = {
                if (text.isBlank()) {
                    error = strings.emptyField
                    return@Button
                }
                scope.launch {
                    container.reviewRepository.add(tourId, user.id, user.fullName, user.avatarUri, rating, text, photo)
                    onBack()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) { Text(strings.publishReview) }
    }
}
