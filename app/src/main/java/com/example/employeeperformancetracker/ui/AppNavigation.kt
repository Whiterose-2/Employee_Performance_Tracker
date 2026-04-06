package com.example.employeeperformancetracker.ui // Make sure this matches!

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.employeeperformancetracker.ui.screens.WelcomeScreen // Ensure this imports correctly

@Composable
fun AppNavigation() {
    // This controller remembers where the user is in the app
    val navController = rememberNavController()

    // We tell the app to start at the "welcome" route
    NavHost(navController = navController, startDestination = "welcome") {

        // Screen 1: Welcome
        composable("welcome") {
            WelcomeScreen(
                onLoginClick = { navController.navigate("login") },
                onAdminClick = { navController.navigate("admin_dashboard") }
            )
        }

        // Screen 2: Placeholder for Login (We will build this soon)
        composable("login") {
            // Empty for now
        }

        // Screen 3: Dashboard
        composable("admin_dashboard") {
            com.example.employeeperformancetracker.ui.screens.DashboardScreen()
        }
    }
}