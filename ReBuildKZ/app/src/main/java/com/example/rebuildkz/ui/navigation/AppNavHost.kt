package com.example.rebuildkz.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.rebuildkz.AppContainer
import com.example.rebuildkz.domain.model.UserRole
import com.example.rebuildkz.ui.admin.AdminAddAdminScreen
import com.example.rebuildkz.ui.admin.AdminCategoriesScreen
import com.example.rebuildkz.ui.admin.AdminCitiesScreen
import com.example.rebuildkz.ui.admin.AdminComplaintsScreen
import com.example.rebuildkz.ui.admin.AdminDashboardScreen
import com.example.rebuildkz.ui.admin.AdminListingsScreen
import com.example.rebuildkz.ui.admin.AdminLogsScreen
import com.example.rebuildkz.ui.admin.AdminUsersScreen
import com.example.rebuildkz.ui.admin.AdminViewModel
import com.example.rebuildkz.ui.auth.AuthViewModel
import com.example.rebuildkz.ui.auth.LoginScreen
import com.example.rebuildkz.ui.auth.OnboardingScreen
import com.example.rebuildkz.ui.auth.RegisterScreen
import com.example.rebuildkz.ui.auth.SplashScreen
import com.example.rebuildkz.ui.chat.ChatListScreen
import com.example.rebuildkz.ui.chat.ChatThreadScreen
import com.example.rebuildkz.ui.chat.ChatViewModel
import com.example.rebuildkz.ui.favorites.FavoritesScreen
import com.example.rebuildkz.ui.favorites.FavoritesViewModel
import com.example.rebuildkz.ui.home.CategoryListScreen
import com.example.rebuildkz.ui.home.HomeScreen
import com.example.rebuildkz.ui.home.HomeViewModel
import com.example.rebuildkz.ui.material.AddEditMaterialScreen
import com.example.rebuildkz.ui.material.MaterialDetailScreen
import com.example.rebuildkz.ui.material.MaterialViewModel
import com.example.rebuildkz.ui.profile.MyListingsScreen
import com.example.rebuildkz.ui.profile.ProfileScreen
import com.example.rebuildkz.ui.profile.ProfileViewModel
import com.example.rebuildkz.ui.profile.ReportScreen
import com.example.rebuildkz.ui.search.SearchScreen
import com.example.rebuildkz.ui.search.SearchViewModel

@Composable
fun AppNavHost(container: AppContainer) {
    val nav = rememberNavController()
    val snackbar = remember { SnackbarHostState() }
    val factory = container.factory
    val authVm: AuthViewModel = viewModel(factory = factory)
    val homeVm: HomeViewModel = viewModel(factory = factory)
    val searchVm: SearchViewModel = viewModel(factory = factory)
    val materialVm: MaterialViewModel = viewModel(factory = factory)
    val favoritesVm: FavoritesViewModel = viewModel(factory = factory)
    val chatVm: ChatViewModel = viewModel(factory = factory)
    val profileVm: ProfileViewModel = viewModel(factory = factory)
    val adminVm: AdminViewModel = viewModel(factory = factory)

    val user by authVm.currentUser.collectAsStateWithLifecycle()
    val backStack by nav.currentBackStackEntryAsState()
    val route = backStack?.destination?.route
    val showBottom = route in Routes.bottomTabs

    LaunchedEffect(user, route) {
        if (route in Routes.adminRoutes && user?.role != UserRole.ADMIN) {
            nav.navigate(Routes.Home) {
                popUpTo(nav.graph.findStartDestination().id) { inclusive = false }
            }
        }
    }

    fun goLoggedIn(isAdmin: Boolean) {
        val dest = if (isAdmin) Routes.Admin else Routes.Home
        nav.navigate(dest) { popUpTo(Routes.Splash) { inclusive = true } }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbar) },
        bottomBar = {
            if (showBottom) {
                NavigationBar {
                    NavigationBarItem(
                        selected = route == Routes.Home,
                        onClick = { nav.tab(Routes.Home) },
                        icon = { Icon(Icons.Filled.Home, contentDescription = null) },
                        label = { Text("Басты бет") }
                    )
                    NavigationBarItem(
                        selected = route == Routes.Search,
                        onClick = { nav.tab(Routes.Search) },
                        icon = { Icon(Icons.Filled.Search, contentDescription = null) },
                        label = { Text("Іздеу") }
                    )
                    NavigationBarItem(
                        selected = route == Routes.Add,
                        onClick = { nav.tab(Routes.Add) },
                        icon = { Icon(Icons.Filled.Add, contentDescription = null) },
                        label = { Text("Қосу") }
                    )
                    NavigationBarItem(
                        selected = route == Routes.Favorites,
                        onClick = { nav.tab(Routes.Favorites) },
                        icon = { Icon(Icons.Filled.Favorite, contentDescription = null) },
                        label = { Text("Таңдаулы") }
                    )
                    NavigationBarItem(
                        selected = route == Routes.Profile,
                        onClick = { nav.tab(Routes.Profile) },
                        icon = { Icon(Icons.Filled.Person, contentDescription = null) },
                        label = { Text("Профиль") }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = Routes.Splash,
            modifier = Modifier.padding(padding)
        ) {
            composable(Routes.Splash) {
                SplashScreen(
                    viewModel = authVm,
                    onOnboarding = { nav.navigate(Routes.Onboarding) { popUpTo(Routes.Splash) { inclusive = true } } },
                    onHome = { nav.navigate(Routes.Home) { popUpTo(Routes.Splash) { inclusive = true } } },
                    onAdmin = { nav.navigate(Routes.Admin) { popUpTo(Routes.Splash) { inclusive = true } } }
                )
            }
            composable(Routes.Onboarding) {
                OnboardingScreen(
                    onLogin = { nav.navigate(Routes.Login) },
                    onRegister = { nav.navigate(Routes.Register) }
                )
            }
            composable(Routes.Login) {
                LoginScreen(authVm, onRegister = { nav.navigate(Routes.Register) }, onLoggedIn = ::goLoggedIn)
            }
            composable(Routes.Register) {
                RegisterScreen(authVm, onLogin = { nav.navigate(Routes.Login) }, onRegistered = ::goLoggedIn)
            }
            composable(Routes.Home) {
                HomeScreen(
                    viewModel = homeVm,
                    onOpenMaterial = { nav.navigate(Routes.material(it)) },
                    onOpenCategory = { nav.navigate(Routes.category(it)) }
                )
            }
            composable(Routes.Category, arguments = listOf(navArgument("id") { type = NavType.LongType })) {
                CategoryListScreen(
                    viewModel = homeVm,
                    categoryId = it.arguments?.getLong("id") ?: 0L,
                    onOpenMaterial = { id -> nav.navigate(Routes.material(id)) }
                )
            }
            composable(Routes.Search) {
                SearchScreen(
                    viewModel = searchVm,
                    showFilters = false,
                    onOpenFilters = { nav.navigate(Routes.Filters) },
                    onCloseFilters = {},
                    onOpenMaterial = { nav.navigate(Routes.material(it)) }
                )
            }
            composable(Routes.Filters) {
                SearchScreen(
                    viewModel = searchVm,
                    showFilters = true,
                    onOpenFilters = {},
                    onCloseFilters = { nav.popBackStack() },
                    onOpenMaterial = { nav.navigate(Routes.material(it)) }
                )
            }
            composable(Routes.Add) {
                AddEditMaterialScreen(materialId = null, viewModel = materialVm, onSaved = { nav.tab(Routes.Home) })
            }
            composable(Routes.Favorites) {
                FavoritesScreen(favoritesVm, onOpenMaterial = { nav.navigate(Routes.material(it)) })
            }
            composable(Routes.Profile) {
                ProfileScreen(
                    viewModel = profileVm,
                    onMyListings = { nav.navigate(Routes.MyListings) },
                    onChats = { nav.navigate(Routes.Chats) },
                    onAdmin = { nav.navigate(Routes.Admin) },
                    onLoggedOut = {
                        nav.navigate(Routes.Login) { popUpTo(Routes.Home) { inclusive = true } }
                    }
                )
            }
            composable(Routes.Material, arguments = listOf(navArgument("id") { type = NavType.LongType })) {
                val id = it.arguments?.getLong("id") ?: 0L
                MaterialDetailScreen(
                    materialId = id,
                    viewModel = materialVm,
                    onChat = { chatId -> nav.navigate(Routes.chat(chatId)) },
                    onEdit = { mid -> nav.navigate(Routes.edit(mid)) },
                    onReport = { mid -> nav.navigate(Routes.report(mid)) },
                    onDeleted = { nav.popBackStack() }
                )
            }
            composable(Routes.Edit, arguments = listOf(navArgument("id") { type = NavType.LongType })) {
                AddEditMaterialScreen(
                    materialId = it.arguments?.getLong("id"),
                    viewModel = materialVm,
                    onSaved = { nav.popBackStack() }
                )
            }
            composable(Routes.Report, arguments = listOf(navArgument("id") { type = NavType.LongType })) {
                ReportScreen(it.arguments?.getLong("id") ?: 0L, materialVm) { nav.popBackStack() }
            }
            composable(Routes.MyListings) {
                MyListingsScreen(
                    profileVm,
                    onOpen = { nav.navigate(Routes.material(it)) },
                    onEdit = { nav.navigate(Routes.edit(it)) }
                )
            }
            composable(Routes.Chats) {
                ChatListScreen(chatVm, onOpen = { nav.navigate(Routes.chat(it)) })
            }
            composable(Routes.Chat, arguments = listOf(navArgument("id") { type = NavType.LongType })) {
                ChatThreadScreen(it.arguments?.getLong("id") ?: 0L, chatVm)
            }
            composable(Routes.Admin) {
                AdminDashboardScreen(
                    adminVm,
                    onUsers = { nav.navigate(Routes.AdminUsers) },
                    onListings = { nav.navigate(Routes.AdminListings) },
                    onPending = { nav.navigate(Routes.AdminPending) },
                    onCategories = { nav.navigate(Routes.AdminCategories) },
                    onCities = { nav.navigate(Routes.AdminCities) },
                    onComplaints = { nav.navigate(Routes.AdminComplaints) },
                    onLogs = { nav.navigate(Routes.AdminLogs) },
                    onAddAdmin = { nav.navigate(Routes.AdminAdd) }
                )
            }
            composable(Routes.AdminUsers) { AdminUsersScreen(adminVm) }
            composable(Routes.AdminListings) {
                AdminListingsScreen(adminVm, pendingOnly = false, onOpen = { nav.navigate(Routes.material(it)) })
            }
            composable(Routes.AdminPending) {
                AdminListingsScreen(adminVm, pendingOnly = true, onOpen = { nav.navigate(Routes.material(it)) })
            }
            composable(Routes.AdminCategories) { AdminCategoriesScreen(adminVm) }
            composable(Routes.AdminCities) { AdminCitiesScreen(adminVm) }
            composable(Routes.AdminComplaints) { AdminComplaintsScreen(adminVm) }
            composable(Routes.AdminLogs) { AdminLogsScreen(adminVm) }
            composable(Routes.AdminAdd) { AdminAddAdminScreen(adminVm) { nav.popBackStack() } }
        }
    }
}

private fun androidx.navigation.NavHostController.tab(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
