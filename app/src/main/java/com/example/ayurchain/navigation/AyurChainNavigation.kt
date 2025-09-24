package com.example.ayurchain.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.ayurchain.ui.screens.auth.LoginScreen
import com.example.ayurchain.ui.screens.auth.RegisterScreen
import com.example.ayurchain.ui.screens.dashboard.DashboardScreen
import com.example.ayurchain.ui.screens.collection.CollectionFlowScreen
import com.example.ayurchain.ui.screens.pending.PendingUploadsScreen
import com.example.ayurchain.ui.screens.history.HistoryScreen
import com.example.ayurchain.ui.screens.profile.ProfileScreen
import com.example.ayurchain.ui.screens.notifications.NotificationsScreen
import com.example.ayurchain.ui.screens.splash.SplashScreen
import com.example.ayurchain.ui.screens.role.RoleSelectionScreen
import com.example.ayurchain.ui.screens.qr.QRScannerScreen
import com.example.ayurchain.ui.screens.story.HerbStoryScreen

@Composable
fun VisuddhaNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(navController = navController)
        }
        
        composable(Screen.RoleSelection.route) {
            RoleSelectionScreen(navController = navController)
        }
        
        composable(Screen.Login.route) {
            LoginScreen(navController = navController)
        }
        
        composable(Screen.Register.route) {
            RegisterScreen(navController = navController)
        }
        
        composable(Screen.Dashboard.route) {
            DashboardScreen(navController = navController)
        }
        
        composable(Screen.CollectionFlow.route) {
            CollectionFlowScreen(navController = navController)
        }
        
        composable(Screen.PendingUploads.route) {
            PendingUploadsScreen(navController = navController)
        }
        
        composable(Screen.History.route) {
            HistoryScreen(navController = navController)
        }
        
        composable(Screen.Profile.route) {
            ProfileScreen(navController = navController)
        }
        
        composable(Screen.Notifications.route) {
            NotificationsScreen(navController = navController)
        }
        
        composable(Screen.QRScanner.route) {
            QRScannerScreen(navController = navController)
        }
        
        composable(Screen.HerbStory.route) { backStackEntry ->
            val herbId = backStackEntry.arguments?.getString("herbId") ?: ""
            HerbStoryScreen(
                navController = navController,
                herbId = herbId
            )
        }
    }
}
