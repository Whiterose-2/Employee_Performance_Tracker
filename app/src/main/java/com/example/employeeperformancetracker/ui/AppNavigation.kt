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
            // Hide the bar ONLY on the Welcome screen
            if (currentRoute != "welcome") {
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
        // innerPadding ensures the screen content sits ABOVE the navigation bar
        NavHost(
            navController = navController,
            startDestination = "welcome",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("welcome") {
                WelcomeScreen(
                    onLoginClick = { navController.navigate("admin_dashboard") },
                    onAdminClick = { navController.navigate("admin_dashboard") }
                )
            }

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