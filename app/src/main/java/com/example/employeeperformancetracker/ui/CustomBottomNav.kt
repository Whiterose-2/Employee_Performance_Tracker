package com.example.employeeperformancetracker.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun CustomBottomNav(
    currentRoute: String?,
    onNavigate: (String) -> Unit
) {
    Surface(
        color = Color.White,
        modifier = Modifier.fillMaxWidth(),
        shadowElevation = 16.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth() // CRITICAL: Makes the bar span the whole screen
                .padding(vertical = 12.dp)
                .navigationBarsPadding(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Dashboard Icon
            IconButton(onClick = { onNavigate("admin_dashboard") }) {
                Icon(
                    imageVector = Icons.Default.Dashboard,
                    contentDescription = "Home",
                    tint = if (currentRoute == "admin_dashboard") Color(0xFF3949AB) else Color.LightGray,
                    modifier = Modifier.size(28.dp)
                )
            }
            // Employee List Icon
            IconButton(onClick = { onNavigate("employee_list") }) {
                Icon(
                    imageVector = Icons.Default.People,
                    contentDescription = "Employees",
                    tint = if (currentRoute == "employee_list") Color(0xFF3949AB) else Color.LightGray,
                    modifier = Modifier.size(28.dp)
                )
            }
            // Analytics Icon
            IconButton(onClick = { onNavigate("analytics") }) {
                Icon(
                    imageVector = Icons.Default.BarChart,
                    contentDescription = "Analytics",
                    tint = if (currentRoute == "analytics") Color(0xFF3949AB) else Color.LightGray,
                    modifier = Modifier.size(28.dp)
                )
            }
            // Settings Icon
            IconButton(onClick = { /* Add settings route if needed */ }) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Settings",
                    tint = Color.LightGray,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}