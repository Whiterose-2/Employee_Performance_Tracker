package com.example.employeeperformancetracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.employeeperformancetracker.data.EmployeeRepository
import com.example.employeeperformancetracker.ui.AppNavigation
import com.example.employeeperformancetracker.ui.EmployeeViewModel
import com.example.employeeperformancetracker.ui.EmployeeViewModelFactory
import com.example.employeeperformancetracker.ui.theme.EmployeePerformanceTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EmployeePerformanceTrackerTheme {
                // Initialize Repository
                val repository = EmployeeRepository()

                // Initialize ViewModel using a factory
                val viewModel: EmployeeViewModel = viewModel(
                    factory = EmployeeViewModelFactory(repository)
                )

                AppNavigation(viewModel = viewModel)
            }
        }
    }
}