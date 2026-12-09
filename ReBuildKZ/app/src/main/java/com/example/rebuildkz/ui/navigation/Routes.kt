package com.example.rebuildkz.ui.navigation

object Routes {
    const val Splash = "splash"
    const val Onboarding = "onboarding"
    const val Login = "login"
    const val Register = "register"

    const val Home = "home"
    const val Category = "category/{id}"
    const val Search = "search"
    const val Filters = "filters"
    const val Add = "add"
    const val Favorites = "favorites"
    const val Profile = "profile"

    const val Material = "material/{id}"
    const val Edit = "edit/{id}"
    const val Report = "report/{id}"
    const val MyListings = "my_listings"
    const val Chats = "chats"
    const val Chat = "chat/{id}"

    const val Admin = "admin"
    const val AdminUsers = "admin_users"
    const val AdminListings = "admin_listings"
    const val AdminPending = "admin_pending"
    const val AdminCategories = "admin_categories"
    const val AdminCities = "admin_cities"
    const val AdminComplaints = "admin_complaints"
    const val AdminLogs = "admin_logs"
    const val AdminAdd = "admin_add"

    fun category(id: Long) = "category/$id"
    fun material(id: Long) = "material/$id"
    fun edit(id: Long) = "edit/$id"
    fun report(id: Long) = "report/$id"
    fun chat(id: Long) = "chat/$id"

    val bottomTabs = setOf(Home, Search, Add, Favorites, Profile)
    val adminRoutes = setOf(
        Admin, AdminUsers, AdminListings, AdminPending,
        AdminCategories, AdminCities, AdminComplaints, AdminLogs, AdminAdd
    )
}
