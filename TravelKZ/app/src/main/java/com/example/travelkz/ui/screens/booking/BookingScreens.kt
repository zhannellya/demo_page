package com.example.travelkz.ui.screens.booking

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.travelkz.di.LocalAppContainer
import com.example.travelkz.domain.model.PaymentMethod
import com.example.travelkz.domain.model.User
import com.example.travelkz.ui.components.BookingCard
import com.example.travelkz.ui.components.ConfirmDialog
import com.example.travelkz.ui.components.EmptyState
import com.example.travelkz.ui.components.PriceText
import com.example.travelkz.ui.components.TravelKZTopBar
import com.example.travelkz.ui.l10n.LocalAppLanguage
import com.example.travelkz.ui.l10n.LocalStrings
import com.example.travelkz.utils.BookingDates
import com.example.travelkz.utils.BookingPriceCalculator
import com.example.travelkz.utils.Formatters
import com.example.travelkz.utils.viewModelFactory
import com.example.travelkz.viewmodel.BookingViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun BookingScreen(tourId: String, user: User, onBack: () -> Unit, onSuccess: (String) -> Unit) {
    val strings = LocalStrings.current
    val language = LocalAppLanguage.current
    val container = LocalAppContainer.current
    val vm: BookingViewModel = viewModel(
        factory = viewModelFactory {
            BookingViewModel(tourId, user, container.tourRepository, container.bookingRepository, container.notificationRepository)
        }
    )
    val state by vm.state.collectAsStateWithLifecycle()
    LaunchedEffect(state.created) {
        state.created?.let { onSuccess(it.id) }
    }
    val tour = state.tour ?: return
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        TravelKZTopBar(strings.bookNow, onBack)
        Text(strings.bookingShort, fontWeight = FontWeight.Bold)
        Text(tour.name.of(language))
        PriceText(tour.pricePerPerson)
        Text("${strings.spotsLeft}: ${tour.availableSpots}")
        Spacer(Modifier.height(8.dp))
        Text(strings.startDate, fontWeight = FontWeight.SemiBold)
        Text(strings.dateUntil2027, color = MaterialTheme.colorScheme.onSurfaceVariant)
        val openDates = BookingDates.selectable(tour.availableDates)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            openDates.forEach { date ->
                FilterChip(
                    selected = state.startDate == date,
                    onClick = { vm.update { it.copy(startDate = date, error = null) } },
                    label = { Text(Formatters.isoToDisplay(date)) }
                )
            }
        }
        var showPicker by remember { mutableStateOf(false) }
        OutlinedButton(
            onClick = { showPicker = true },
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            shape = RoundedCornerShape(16.dp)
        ) { Text(strings.pickCalendarDate) }
        if (state.startDate.isNotBlank()) {
            Text("${strings.selectDate}: ${Formatters.isoToDisplay(state.startDate)}")
        }
        if (showPicker) {
            val pickerState = rememberDatePickerState(
                initialSelectedDateMillis = BookingDates.isoToMillis(state.startDate) ?: BookingDates.todayMillis(),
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
                            vm.update { it.copy(startDate = BookingDates.millisToIso(millis), error = null) }
                        }
                        showPicker = false
                    }) { Text(strings.confirm) }
                },
                dismissButton = {
                    TextButton(onClick = { showPicker = false }) { Text(strings.cancel) }
                }
            ) { DatePicker(state = pickerState) }
        }
        Stepper(strings.adultCount, state.adults) { value -> vm.update { it.copy(adults = value.coerceAtLeast(0)) } }
        Stepper(strings.childCount, state.children) { value -> vm.update { it.copy(children = value.coerceAtLeast(0)) } }
        OutlinedTextField(state.fullName, { v -> vm.update { it.copy(fullName = v) } }, label = { Text(strings.fullName) }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(state.phone, { v -> vm.update { it.copy(phone = v) } }, label = { Text(strings.phone) }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(state.email, { v -> vm.update { it.copy(email = v) } }, label = { Text(strings.email) }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(state.comment, { v -> vm.update { it.copy(comment = v) } }, label = { Text(strings.specialWish) }, modifier = Modifier.fillMaxWidth())
        Text(strings.paymentMethod, fontWeight = FontWeight.SemiBold)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            PaymentChip(strings.kaspi, state.paymentMethod == PaymentMethod.KASPI) { vm.update { it.copy(paymentMethod = PaymentMethod.KASPI) } }
            PaymentChip(strings.bankCard, state.paymentMethod == PaymentMethod.CARD) { vm.update { it.copy(paymentMethod = PaymentMethod.CARD) } }
            PaymentChip(strings.cash, state.paymentMethod == PaymentMethod.CASH) { vm.update { it.copy(paymentMethod = PaymentMethod.CASH) } }
        }
        Text("${strings.adults}: ${Formatters.price(tour.pricePerPerson * state.adults, language)}")
        Text("${strings.children}: ${Formatters.price(BookingPriceCalculator.childPrice(tour.pricePerPerson) * state.children, language)}")
        Text(strings.total, fontWeight = FontWeight.Bold)
        PriceText(state.total)
        state.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        if (state.loading) Text(strings.paymentProcessing)
        Button(
            onClick = {
                vm.submit(strings.emptyField, strings.guestCountError, strings.noSpotsError, strings.pastDateError, strings.bookingError)
            },
            enabled = !state.loading,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) { Text(strings.confirmBooking) }
    }
}

@Composable
private fun Stepper(label: String, value: Int, onChange: (Int) -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { onChange(value - 1) }, enabled = value > 0) { Text("-") }
            Text("$value")
            Button(onClick = { onChange(value + 1) }) { Text("+") }
        }
    }
}

@Composable
private fun PaymentChip(label: String, selected: Boolean, onClick: () -> Unit) {
    FilterChip(selected = selected, onClick = onClick, label = { Text(label) })
}

@Composable
fun BookingSuccessScreen(bookingId: String, onBookings: () -> Unit, onHome: () -> Unit) {
    val strings = LocalStrings.current
    val container = LocalAppContainer.current
    var number by remember { mutableStateOf("") }
    var total by remember { mutableIntStateOf(0) }
    LaunchedEffect(bookingId) {
        val booking = container.bookingRepository.get(bookingId)
        number = booking?.bookingNumber.orEmpty()
        total = booking?.totalPrice ?: 0
    }
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center) {
        Text(strings.bookingSuccess, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        Text("${strings.bookingNumber}: $number")
        PriceText(total)
        Spacer(Modifier.height(20.dp))
        Button(onClick = onBookings, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) { Text(strings.goToBookings) }
        Button(onClick = onHome, modifier = Modifier.fillMaxWidth().padding(top = 8.dp), shape = RoundedCornerShape(16.dp)) { Text(strings.home) }
    }
}

@Composable
fun MyBookingsScreen(userId: String, onBack: () -> Unit, onChat: (String) -> Unit) {
    val strings = LocalStrings.current
    val language = LocalAppLanguage.current
    val container = LocalAppContainer.current
    val bookings by container.bookingRepository.observe(userId).collectAsStateWithLifecycle(emptyList())
    val tours by container.tourRepository.observeTours().collectAsStateWithLifecycle(emptyList())
    var tab by remember { mutableIntStateOf(0) }
    var cancelId by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()
    val active = bookings.filter { it.isActive }
    val past = bookings.filter { !it.isActive }
    val visible = if (tab == 0) active else past
    Column(Modifier.fillMaxSize()) {
        TravelKZTopBar(strings.myBookings, onBack)
        TabRow(tab) {
            Tab(tab == 0, { tab = 0 }, text = { Text(strings.activeBookings) })
            Tab(tab == 1, { tab = 1 }, text = { Text(strings.pastBookings) })
        }
        if (visible.isEmpty()) EmptyState(strings.emptyBookings)
        else LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(visible, key = { it.id }) { booking ->
                val tour = tours.firstOrNull { it.id == booking.tourId }
                BookingCard(
                    booking = booking,
                    tourTitle = tour?.name?.of(language) ?: booking.tourId,
                    onOpen = {},
                    onCancel = if (booking.isActive) ({ cancelId = booking.id }) else null,
                    onChat = {
                        scope.launch {
                            val organizer = tour?.organizer ?: return@launch
                            val chat = container.chatRepository.openChat(userId, organizer, tour.id)
                            onChat(chat.id)
                        }
                    }
                )
            }
        }
    }
    ConfirmDialog(strings.cancelConfirm, cancelId != null, {
        scope.launch { cancelId?.let { container.bookingRepository.cancel(it) } }
        cancelId = null
    }, { cancelId = null })
}
