package com.example.ayurchain.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object RoleSelection : Screen("role_selection")
    object Login : Screen("login")
    object Register : Screen("register")
    object Dashboard : Screen("dashboard")
    object CollectionFlow : Screen("collection_flow")
    object PendingUploads : Screen("pending_uploads")
    object History : Screen("history")
    object Profile : Screen("profile")
    object Notifications : Screen("notifications")
    object QRScanner : Screen("qr_scanner")
    object HerbStory : Screen("herb_story/{herbId}") {
        fun createRoute(herbId: String) = "herb_story/$herbId"
    }
}
