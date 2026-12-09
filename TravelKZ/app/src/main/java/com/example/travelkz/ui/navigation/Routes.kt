package com.example.travelkz.ui.navigation

object Routes {
    const val SPLASH = "splash"
    const val ONBOARDING = "onboarding"
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val FORGOT = "forgot"
    const val HOME = "home"
    const val TOURS = "tours?category={category}&region={region}"
    const val TOURS_ROOT = "tours"
    const val TOUR_DETAIL = "tour/{tourId}"
    const val SEARCH = "search"
    const val MAP = "map?tourId={tourId}"
    const val FAVORITES = "favorites"
    const val BOOKING = "booking/{tourId}"
    const val BOOKING_SUCCESS = "booking_success/{bookingId}"
    const val MY_BOOKINGS = "my_bookings"
    const val CHAT_LIST = "chat_list"
    const val CHAT = "chat/{chatId}"
    const val PROFILE = "profile"
    const val EDIT_PROFILE = "edit_profile"
    const val REVIEWS = "reviews/{tourId}"
    const val ADD_REVIEW = "add_review/{tourId}"
    const val NOTIFICATIONS = "notifications"
    const val SETTINGS = "settings"
    const val ABOUT = "about/{type}"
    const val MY_REVIEWS = "my_reviews"
    const val ADMIN_HOME = "admin_home"
    const val ADMIN_ADD_TOUR = "admin_add_tour"
    const val ADMIN_CHATS = "admin_chats"

    fun tours(category: String? = null, region: String? = null) =
        "tours?category=${category.orEmpty()}&region=${region.orEmpty()}"

    fun tourDetail(id: String) = "tour/$id"
    fun booking(id: String) = "booking/$id"
    fun bookingSuccess(id: String) = "booking_success/$id"
    fun chat(id: String) = "chat/$id"
    fun reviews(id: String) = "reviews/$id"
    fun addReview(id: String) = "add_review/$id"
    fun map(tourId: String? = null) = if (tourId == null) "map?tourId=" else "map?tourId=$tourId"
    fun about(type: String = "about") = "about/$type"

    val mainTabs = setOf(HOME, TOURS_ROOT, FAVORITES, CHAT_LIST, PROFILE)
    val adminTabs = setOf(ADMIN_HOME, ADMIN_CHATS, PROFILE)
}
