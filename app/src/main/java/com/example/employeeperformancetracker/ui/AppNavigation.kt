package com.example.employeeperformancetracker.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.employeeperformancetracker.ui.screens.*

@Composable
fun AppNavigation(viewModel: EmployeeViewModel) {
    val navController = rememberNavController()

    // Tracks the current screen name
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            // Hide the bar on BOTH the Welcome and Login screens
            if (currentRoute != "welcome" && currentRoute != "login") {
                CustomBottomNav(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo("admin_dashboard") { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "welcome", // YOUR WELCOME SCREEN IS BACK IN CHARGE
            modifier = Modifier.padding(innerPadding)
        ) {

            // --- 1. YOUR ORIGINAL WELCOME SCREEN ---
            composable("welcome") {
                WelcomeScreen(
                    // Both buttons now correctly route to the login screen
                    onLoginClick = { navController.navigate("login") },
                    onAdminClick = { navController.navigate("login") }
                )
            }

            // --- 2. THE NEW UNIFIED LOGIN SCREEN ---
            composable("login") {
                LoginScreen(
                    onAdminLoginSuccess = {
                        navController.navigate("admin_dashboard") {
                            // Clears the backstack so they can't hit 'back' to go to login
                            popUpTo("login") { inclusive = true }
                            popUpTo("welcome") { inclusive = true }
                        }
                    },
                    onEmployeeLoginSuccess = {
                        // Placeholder for when you get permission to build the Employee side
                    }
                )
            }

            // --- ADMIN DASHBOARD ---
            composable("admin_dashboard") {
                DashboardScreen(
                    onViewEmployeesClick = { navController.navigate("employee_list") },
                    onViewAnalyticsClick = { navController.navigate("analytics") }
                )
            }

            composable("employee_list") {
                EmployeeListScreen(
                    viewModel = viewModel,
                    onAddEmployeeClick = { navController.navigate("add_employee") },
                    onEmployeeClick = { id -> navController.navigate("employee_details/$id") }
                )
            }

            composable("add_employee") {
                AddEmployeeScreen(viewModel, onNavigateBack = { navController.popBackStack() })
            }

            composable(
                route = "employee_details/{employeeId}",
                arguments = listOf(navArgument("employeeId") { type = NavType.IntType })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getInt("employeeId") ?: 0
                EmployeeDetailsScreen(
                    employeeId = id,
                    viewModel = viewModel,
                    onNavigateBack = { navController.popBackStack() },
                    onAssignTaskClick = { empId -> navController.navigate("assign_task/$empId") },
                    onEvaluateClick = { empId -> navController.navigate("evaluate_performance/$empId") }
                )
            }

            composable("analytics") {
                AnalyticsScreen(viewModel, onNavigateBack = { navController.popBackStack() })
            }

            composable(
                route = "assign_task/{employeeId}",
                arguments = listOf(navArgument("employeeId") { type = NavType.IntType })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getInt("employeeId") ?: 0
                AssignTaskScreen(id, viewModel, onNavigateBack = { navController.popBackStack() })
            }

            composable(
                route = "evaluate_performance/{employeeId}",
                arguments = listOf(navArgument("employeeId") { type = NavType.IntType })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getInt("employeeId") ?: 0
                PerformanceEvaluationScreen(id, viewModel, onNavigateBack = { navController.popBackStack() })
            }
        }
    }
}