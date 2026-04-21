package com.example.employeeperformancetracker.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.employeeperformancetracker.ui.EmployeeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreen(
    viewModel: EmployeeViewModel,
    onNavigateBack: () -> Unit
) {
    // UPDATED: Standardizing call names to match the updated ViewModel
    val employees by viewModel.allEmployees.collectAsState()
    val evaluations by viewModel.allEvaluations.collectAsState()

    val primaryColor = Color(0xFF3949AB)
    val backgroundColor = Color(0xFFFAFAFA)
    val accentGreen = Color(0xFF43A047)
    val pieColors = listOf(Color(0xFF3949AB), Color(0xFF43A047), Color(0xFFFFC107), Color(0xFFF44336), Color(0xFF9C27B0))

    // --- DATA PROCESSING ---

    // 1. Calculate Average Rating Per Employee
    val employeeAverages = employees.map { emp ->
        val empEvals = evaluations.filter { it.employeeId == emp.id }
        // UPDATED: Using 'rating' property from our updated Performance model
        val avg = if (empEvals.isNotEmpty()) empEvals.map { it.rating }.average().toFloat() else 0f
        emp to avg
    }.filter { it.second > 0f }

    // 2. Top 3 Performers
    val topPerformers = employeeAverages.sortedByDescending { it.second }.take(3)

    // 3. Departmental Averages for Pie Chart
    val deptAverages = employeeAverages.groupBy { it.first.department }
        .mapValues { entry -> entry.value.map { it.second }.average().toFloat() }

    Box(
        modifier = Modifier.fillMaxSize().background(backgroundColor)
    ) {
        // Curved Top Background
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(color = primaryColor, shape = RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp))
        )

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = { Text("Company Analytics", color = Color.White, fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = onNavigateBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 20.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                if (employeeAverages.isEmpty()) {
                    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                        Text("Not enough data. Please add performance evaluations first.", modifier = Modifier.padding(24.dp), color = Color.Gray)
                    }
                } else {
                    // SECTION 1: Top 3 Performers
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                    ) {
                        Column(modifier = Modifier.padding(24.dp)) {
                            Text("🏅 Top 3 Performers", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = primaryColor)
                            Spacer(modifier = Modifier.height(16.dp))
                            topPerformers.forEachIndexed { index, data ->
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier.size(36.dp).clip(CircleShape).background(primaryColor.copy(alpha = 0.1f)),
                                            contentAlignment = Alignment.Center
                                        ) { Text("${index + 1}", fontWeight = FontWeight.Bold, color = primaryColor) }
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column {
                                            Text(data.first.name, fontWeight = FontWeight.Bold, color = Color.Black)
                                            Text(data.first.department, fontSize = 12.sp, color = Color.Gray)
                                        }
                                    }
                                    Text(String.format("%.1f ★", data.second), fontWeight = FontWeight.ExtraBold, color = accentGreen)
                                }
                                if (index < topPerformers.size - 1) HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // SECTION 2: Custom Bar Chart (Employee Averages)
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                    ) {
                        Column(modifier = Modifier.padding(24.dp)) {
                            Text("📊 Average Rating by Employee", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = primaryColor)
                            Spacer(modifier = Modifier.height(24.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth().height(150.dp),
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                verticalAlignment = Alignment.Bottom
                            ) {
                                employeeAverages.take(5).forEach { data ->
                                    val heightPercentage = (data.second / 5f)
                                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Bottom) {
                                        Text(String.format("%.1f", data.second), fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.DarkGray)
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Box(
                                            modifier = Modifier
                                                .width(30.dp)
                                                .fillMaxHeight(heightPercentage)
                                                .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                                                .background(primaryColor)
                                        )
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(data.first.name.take(4), fontSize = 10.sp, color = Color.Gray)
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // SECTION 3: Custom Pie Chart (Department Comparison)
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                    ) {
                        Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("🥧 Department Performance", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = primaryColor, modifier = Modifier.align(Alignment.Start))
                            Spacer(modifier = Modifier.height(32.dp))

                            val totalSum = deptAverages.values.sum()
                            var startAngle = -90f

                            Canvas(modifier = Modifier.size(160.dp)) {
                                deptAverages.values.forEachIndexed { index, value ->
                                    val sweepAngle = (value / totalSum) * 360f
                                    drawArc(
                                        color = pieColors[index % pieColors.size],
                                        startAngle = startAngle,
                                        sweepAngle = sweepAngle,
                                        useCenter = false,
                                        size = Size(size.width, size.height),
                                        style = Stroke(width = 60f, cap = StrokeCap.Butt)
                                    )
                                    startAngle += sweepAngle
                                }
                            }

                            Spacer(modifier = Modifier.height(32.dp))

                            // Pie Chart Legend
                            Column(modifier = Modifier.fillMaxWidth()) {
                                deptAverages.keys.forEachIndexed { index, dept ->
                                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
                                        Box(modifier = Modifier.size(16.dp).clip(CircleShape).background(pieColors[index % pieColors.size]))
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(dept, fontSize = 14.sp, color = Color.DarkGray, modifier = Modifier.weight(1f))
                                        Text(String.format("%.1f ★", deptAverages[dept]), fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}