package com.example.travelkz.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.travelkz.di.LocalAppContainer
import com.example.travelkz.ui.components.TravelKZBottomBar
import com.example.travelkz.ui.screens.auth.ForgotPasswordScreen
import com.example.travelkz.ui.screens.auth.LoginScreen
import com.example.travelkz.ui.screens.auth.RegisterScreen
import com.example.travelkz.ui.screens.booking.BookingScreen
import com.example.travelkz.ui.screens.booking.BookingSuccessScreen
import com.example.travelkz.ui.screens.booking.MyBookingsScreen
import com.example.travelkz.ui.screens.chat.ChatListScreen
import com.example.travelkz.ui.screens.chat.ChatScreen
import com.example.travelkz.ui.screens.details.TourDetailScreen
import com.example.travelkz.ui.screens.favorites.FavoritesScreen
import com.example.travelkz.ui.screens.home.HomeScreen
import com.example.travelkz.ui.screens.map.MapScreen
import com.example.travelkz.ui.screens.notifications.NotificationsScreen
import com.example.travelkz.ui.screens.onboarding.OnboardingScreen
import com.example.travelkz.ui.screens.profile.EditProfileScreen
import com.example.travelkz.ui.screens.profile.ProfileScreen
import com.example.travelkz.ui.screens.reviews.AddReviewScreen
import com.example.travelkz.ui.screens.reviews.ReviewsScreen
import com.example.travelkz.ui.screens.reviews.UserReviewsScreen
import com.example.travelkz.ui.screens.search.SearchScreen
import com.example.travelkz.ui.screens.settings.AboutScreen
import com.example.travelkz.ui.screens.settings.SettingsScreen
import com.example.travelkz.ui.screens.splash.SplashScreen
import com.example.travelkz.ui.screens.tours.ToursScreen
import com.example.travelkz.viewmodel.SessionViewModel
import kotlinx.coroutines.launch

@Composable
fun TravelKZNavHost(sessionViewModel: SessionViewModel) {
    val session by sessionViewModel.state.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route.orEmpty()
    val showBottomBar = Routes.mainTabs.any { currentRoute.startsWith(it) }
    val userId = session.user?.id.orEmpty()
    val container = LocalAppContainer.current
    val scope = rememberCoroutineScope()

    fun goTab(route: String) {
        navController.navigate(if (route == Routes.TOURS_ROOT) Routes.tours() else route) {
            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun afterLogin() {
        session.user?.id?.let { id ->
            scope.launch {
                container.bookingRepository.seedCompletedIfNeeded(id)
                sessionViewModel.onLoggedIn(id)
            }
        }
        navController.navigate(Routes.HOME) {
            popUpTo(Routes.SPLASH) { inclusive = true }
        }
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                val selected = when {
                    currentRoute.startsWith(Routes.TOURS_ROOT) -> Routes.TOURS_ROOT
                    currentRoute.startsWith(Routes.CHAT_LIST) -> Routes.CHAT_LIST
                    else -> currentRoute.substringBefore("?")
                }
                TravelKZBottomBar(selected, ::goTab)
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Routes.SPLASH,
            modifier = Modifier.padding(padding)
        ) {
            composable(Routes.SPLASH) {
                SplashScreen {
                    val target = when {
                        !session.onboardingDone -> Routes.ONBOARDING
                        session.user == null -> Routes.LOGIN
                        else -> Routes.HOME
                    }
                    navController.navigate(target) { popUpTo(Routes.SPLASH) { inclusive = true } }
                }
            }
            composable(Routes.ONBOARDING) {
                OnboardingScreen {
                    sessionViewModel.completeOnboarding()
                    navController.navigate(Routes.LOGIN) { popUpTo(Routes.ONBOARDING) { inclusive = true } }
                }
            }
            composable(Routes.LOGIN) {
                LoginScreen(
                    demoMode = session.demoMode,
                    onLoggedIn = { afterLogin() },
                    onRegister = { navController.navigate(Routes.REGISTER) },
                    onForgot = { navController.navigate(Routes.FORGOT) }
                )
            }
            composable(Routes.REGISTER) {
                RegisterScreen(onLoggedIn = { afterLogin() }, onLogin = { navController.popBackStack() })
            }
            composable(Routes.FORGOT) { ForgotPasswordScreen(onBack = { navController.popBackStack() }) }
            composable(Routes.HOME) {
                HomeScreen(
                    user = session.user,
                    onSearch = { navController.navigate(Routes.SEARCH) },
                    onNotifications = { navController.navigate(Routes.NOTIFICATIONS) },
                    onTours = { goTab(Routes.TOURS_ROOT) },
                    onTour = { navController.navigate(Routes.tourDetail(it)) },
                    onCategory = { navController.navigate(Routes.tours(category = it)) },
                    onRegion = { navController.navigate(Routes.tours(region = it)) },
                    onMap = { navController.navigate(Routes.map()) }
                )
            }
            composable(
                Routes.TOURS,
                arguments = listOf(
                    navArgument("category") { type = NavType.StringType; defaultValue = "" },
                    navArgument("region") { type = NavType.StringType; defaultValue = "" }
                )
            ) { entry ->
                ToursScreen(
                    userId = userId,
                    initialCategory = entry.arguments?.getString("category")?.ifBlank { null },
                    initialRegion = entry.arguments?.getString("region")?.ifBlank { null },
                    onTour = { navController.navigate(Routes.tourDetail(it)) }
                )
            }
            composable(Routes.TOUR_DETAIL, arguments = listOf(navArgument("tourId") { type = NavType.StringType })) { entry ->
                val tourId = entry.arguments?.getString("tourId").orEmpty()
                TourDetailScreen(
                    tourId = tourId,
                    userId = userId,
                    onBack = { navController.popBackStack() },
                    onBook = { navController.navigate(Routes.booking(tourId)) },
                    onMap = { navController.navigate(Routes.map(tourId)) },
                    onChat = { navController.navigate(Routes.chat(it)) },
                    onReviews = { navController.navigate(Routes.reviews(tourId)) },
                    onSimilar = { navController.navigate(Routes.tourDetail(it)) }
                )
            }
            composable(Routes.SEARCH) {
                SearchScreen(userId, { navController.popBackStack() }, { navController.navigate(Routes.tourDetail(it)) })
            }
            composable(
                Routes.MAP,
                arguments = listOf(navArgument("tourId") { type = NavType.StringType; defaultValue = "" })
            ) { entry ->
                MapScreen(
                    focusTourId = entry.arguments?.getString("tourId")?.ifBlank { null },
                    onBack = { navController.popBackStack() },
                    onTour = { navController.navigate(Routes.tourDetail(it)) }
                )
            }
            composable(Routes.FAVORITES) {
                FavoritesScreen(userId) { navController.navigate(Routes.tourDetail(it)) }
            }
            composable(Routes.BOOKING, arguments = listOf(navArgument("tourId") { type = NavType.StringType })) { entry ->
                val user = session.user ?: return@composable
                BookingScreen(
                    tourId = entry.arguments?.getString("tourId").orEmpty(),
                    user = user,
                    onBack = { navController.popBackStack() },
                    onSuccess = { navController.navigate(Routes.bookingSuccess(it)) { popUpTo(Routes.HOME) } }
                )
            }
            composable(Routes.BOOKING_SUCCESS, arguments = listOf(navArgument("bookingId") { type = NavType.StringType })) { entry ->
                BookingSuccessScreen(
                    bookingId = entry.arguments?.getString("bookingId").orEmpty(),
                    onBookings = { navController.navigate(Routes.MY_BOOKINGS) { popUpTo(Routes.HOME) } },
                    onHome = { navController.navigate(Routes.HOME) { popUpTo(Routes.HOME) { inclusive = true } } }
                )
            }
            composable(Routes.MY_BOOKINGS) {
                MyBookingsScreen(userId, { navController.popBackStack() }) { navController.navigate(Routes.chat(it)) }
            }
            composable(Routes.CHAT_LIST) {
                ChatListScreen(userId, { navController.navigate(Routes.chat(it)) }, {})
            }
            composable(Routes.CHAT, arguments = listOf(navArgument("chatId") { type = NavType.StringType })) { entry ->
                ChatScreen(entry.arguments?.getString("chatId").orEmpty()) { navController.popBackStack() }
            }
            composable(Routes.PROFILE) {
                ProfileScreen(
                    user = session.user,
                    onEdit = { navController.navigate(Routes.EDIT_PROFILE) },
                    onBookings = { navController.navigate(Routes.MY_BOOKINGS) },
                    onFavorites = { goTab(Routes.FAVORITES) },
                    onReviews = { navController.navigate(Routes.MY_REVIEWS) },
                    onNotifications = { navController.navigate(Routes.NOTIFICATIONS) },
                    onSettings = { navController.navigate(Routes.SETTINGS) },
                    onAbout = { navController.navigate(Routes.about("about")) },
                    onSupport = { navController.navigate(Routes.chat(it)) },
                    onLogout = {
                        sessionViewModel.logout()
                        navController.navigate(Routes.LOGIN) { popUpTo(Routes.HOME) { inclusive = true } }
                    }
                )
            }
            composable(Routes.EDIT_PROFILE) {
                session.user?.let { EditProfileScreen(it) { navController.popBackStack() } }
            }
            composable(Routes.REVIEWS, arguments = listOf(navArgument("tourId") { type = NavType.StringType })) { entry ->
                val tourId = entry.arguments?.getString("tourId").orEmpty()
                ReviewsScreen(tourId, session.user, { navController.popBackStack() }) {
                    navController.navigate(Routes.addReview(tourId))
                }
            }
            composable(Routes.MY_REVIEWS) {
                UserReviewsScreen(userId) { navController.popBackStack() }
            }
            composable(Routes.ADD_REVIEW, arguments = listOf(navArgument("tourId") { type = NavType.StringType })) { entry ->
                val user = session.user ?: return@composable
                AddReviewScreen(entry.arguments?.getString("tourId").orEmpty(), user) { navController.popBackStack() }
            }
            composable(Routes.NOTIFICATIONS) {
                NotificationsScreen(userId) { navController.popBackStack() }
            }
            composable(Routes.SETTINGS) {
                SettingsScreen(
                    session = session,
                    onBack = { navController.popBackStack() },
                    onLanguage = sessionViewModel::setLanguage,
                    onTheme = sessionViewModel::setTheme,
                    onNotifications = sessionViewModel::setNotifications,
                    onGeo = sessionViewModel::setGeolocation,
                    onPrivacy = { navController.navigate(Routes.about("privacy")) },
                    onTerms = { navController.navigate(Routes.about("terms")) }
                )
            }
            composable(Routes.ABOUT, arguments = listOf(navArgument("type") { type = NavType.StringType })) { entry ->
                AboutScreen(entry.arguments?.getString("type").orEmpty()) { navController.popBackStack() }
            }
        }
    }
}
