package com.example.employeeperformancetracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.employeeperformancetracker.ui.theme.EmployeePerformanceTrackerTheme
import com.example.employeeperformancetracker.ui.AppNavigation
import com.example.employeeperformancetracker.ui.theme.EmployeePerformanceTrackerTheme // This might be named slightly differently in your project

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EmployeePerformanceTrackerTheme { // Keep whatever theme name Android Studio generated here
                // Tell the app to load our navigation controller
                AppNavigation()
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