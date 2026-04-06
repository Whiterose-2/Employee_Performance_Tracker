package com.example.employeeperformancetracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.employeeperformancetracker.data.EmployeeDatabase
import com.example.employeeperformancetracker.data.EmployeeRepository
import com.example.employeeperformancetracker.ui.theme.EmployeePerformanceTrackerTheme
import com.example.employeeperformancetracker.ui.AppNavigation
import com.example.employeeperformancetracker.ui.EmployeeViewModel
import com.example.employeeperformancetracker.ui.EmployeeViewModelFactory
import com.example.employeeperformancetracker.ui.theme.EmployeePerformanceTrackerTheme // This might be named slightly differently in your project

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Initialize Database
        val database = EmployeeDatabase.getDatabase(this)

        // 2. Initialize Repository
        val repository = EmployeeRepository(
            employeeDao = database.employeeDao(),
            taskDao = database.taskDao(),
            performanceDao = database.performanceDao()
        )

        // 3. Initialize ViewModel using our Factory
        val viewModel: EmployeeViewModel by viewModels {
            EmployeeViewModelFactory(repository)
        }

        setContent {
            EmployeePerformanceTrackerTheme {
                // 4. Pass the ViewModel into our Navigation
                AppNavigation(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    EmployeePerformanceTrackerTheme {
        Greeting("Android")
    }
}