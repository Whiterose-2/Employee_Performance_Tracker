package com.example.employeeperformancetracker.ui

import android.widget.Toast
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.employeeperformancetracker.data.AuthRepository
import com.example.employeeperformancetracker.ui.screens.*
import kotlinx.coroutines.launch

@Composable
fun AppNavigation(viewModel: EmployeeViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val authRepo = remember { AuthRepository() }

    // THIS STATE DRIVES THE LOADING SPINNER
    var isRegisterLoading by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            if (currentRoute != "welcome" && currentRoute != "login" && currentRoute != "register") {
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
            startDestination = "welcome",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("welcome") {
                WelcomeScreen(
                    onLoginClick = { navController.navigate("login") },
                    onAdminClick = { navController.navigate("login") }
                )
            }

            composable("login") {
                LoginScreen(
                    onAdminLoginSuccess = { email, password ->
                        scope.launch {
                            val result = authRepo.loginUser(email, password)
                            result.fold(
                                onSuccess = { role ->
                                    Toast.makeText(context, "Welcome $role!", Toast.LENGTH_SHORT).show()
                                    if (role == "Admin") {
                                        navController.navigate("admin_dashboard") {
                                            popUpTo("login") { inclusive = true }
                                        }
                                    }
                                },
                                onFailure = {
                                    Toast.makeText(context, "Error: ${it.message}", Toast.LENGTH_LONG).show()
                                }
                            )
                        }
                    },
                    onEmployeeLoginSuccess = { _, _ -> },
                    onRegisterClick = { navController.navigate("register") }
                )
            }

            composable("register") {
                RegisterScreen(
                    isLoading = isRegisterLoading,
                    onRegisterClick = { name, email, mobile, role, password ->
                        isRegisterLoading = true
                        scope.launch {
                            try {
                                // FORCE STOP AFTER 10 SECONDS IF FIREBASE HANGS
                                kotlinx.coroutines.withTimeout(10000L) {
                                    val result = authRepo.registerUser(name, email, mobile, role, password)
                                    result.fold(
                                        onSuccess = {
                                            // PERSONALIZED MESSAGE
                                            Toast.makeText(
                                                context,
                                                "Account created for $name! You can now login.",
                                                Toast.LENGTH_LONG
                                            ).show()

                                            navController.navigate("login") {
                                                popUpTo("register") { inclusive = true }
                                            }
                                        },
                                        onFailure = { error ->
                                            // DETAILED ERROR MESSAGE
                                            Toast.makeText(
                                                context,
                                                "Registration Failed: ${error.localizedMessage}",
                                                Toast.LENGTH_LONG
                                            ).show()
                                        }
                                    )
                                }
                            } catch (e: kotlinx.coroutines.TimeoutCancellationException) {
                                Toast.makeText(context, "Connection Timeout. Check Internet.", Toast.LENGTH_LONG).show()
                            } catch (e: Exception) {
                                Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                            } finally {
                                isRegisterLoading = false // THE CIRCLE MUST STOP HERE
                            }
                        }
                    },
                    onBackToLogin = { navController.popBackStack() }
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
                    viewModel,
                    onAddEmployeeClick = { navController.navigate("add_employee") },
                    onEmployeeClick = { navController.navigate("employee_details/$it") }
                )
            }

            composable("add_employee") {
                AddEmployeeScreen(viewModel) { navController.popBackStack() }
            }

            composable("analytics") {
                AnalyticsScreen(viewModel) { navController.popBackStack() }
            }

            composable(
                route = "employee_details/{id}",
                arguments = listOf(navArgument("id") { type = NavType.StringType }) // UPDATED: IntType to StringType
            ) {
                val id = it.arguments?.getString("id") ?: "" // UPDATED: getInt to getString
                EmployeeDetailsScreen(
                    id,
                    viewModel,
                    { navController.popBackStack() },
                    { navController.navigate("assign_task/$it") },
                    { navController.navigate("evaluate_performance/$it") }
                )
            }

            composable(
                route = "assign_task/{id}",
                arguments = listOf(navArgument("id") { type = NavType.StringType }) // UPDATED: IntType to StringType
            ) {
                val id = it.arguments?.getString("id") ?: "" // UPDATED: getInt to getString
                AssignTaskScreen(id, viewModel) { navController.popBackStack() }
            }

            composable(
                route = "evaluate_performance/{id}",
                arguments = listOf(navArgument("id") { type = NavType.StringType }) // UPDATED: IntType to StringType
            ) {
                val id = it.arguments?.getString("id") ?: "" // UPDATED: getInt to getString
                PerformanceEvaluationScreen(id, viewModel) { navController.popBackStack() }
            }
        }
    }
}