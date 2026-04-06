package com.example.employeeperformancetracker.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.employeeperformancetracker.data.Performance
import com.example.employeeperformancetracker.ui.EmployeeViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerformanceEvaluationScreen(
    employeeId: Int,
    viewModel: EmployeeViewModel,
    onNavigateBack: () -> Unit
) {
    // Rating States (1 to 5)
    var qualityScore by remember { mutableStateOf(3) }
    var timelinessScore by remember { mutableStateOf(3) }
    var attendanceScore by remember { mutableStateOf(3) }
    var communicationScore by remember { mutableStateOf(3) }
    var innovationScore by remember { mutableStateOf(3) }

    var remarks by remember { mutableStateOf("") }

    val overallRating = (qualityScore + timelinessScore + attendanceScore + communicationScore + innovationScore) / 5f

    val primaryColor = Color(0xFF3949AB)
    val backgroundColor = Color(0xFFFAFAFA)
    val accentGreen = Color(0xFF43A047)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {
        // Curved Top Background
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(
                    color = primaryColor,
                    shape = RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp)
                )
        )

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = { Text("Evaluate Performance", color = Color.White, fontWeight = FontWeight.Bold) },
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

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(20.dp)
                    ) {

                        // Header with dynamic overall score
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Metrics", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = primaryColor)
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = accentGreen.copy(alpha = 0.1f)
                            ) {
                                Text(
                                    text = String.format(Locale.getDefault(), "Overall: %.1f", overallRating),
                                    color = accentGreen,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }

                        HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))

                        // Interactive Star Ratings
                        StarRatingRow("Quality of Work", qualityScore) { qualityScore = it }
                        StarRatingRow("Timeliness", timelinessScore) { timelinessScore = it }
                        StarRatingRow("Attendance", attendanceScore) { attendanceScore = it }
                        StarRatingRow("Communication", communicationScore) { communicationScore = it }
                        StarRatingRow("Innovation / Initiative", innovationScore) { innovationScore = it }

                        Spacer(modifier = Modifier.height(8.dp))

                        // Remarks Input
                        OutlinedTextField(
                            value = remarks,
                            onValueChange = { remarks = it },
                            label = { Text("Manager Remarks") },
                            leadingIcon = { Icon(Icons.Default.Edit, contentDescription = "Remarks") },
                            modifier = Modifier.fillMaxWidth().height(120.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedIndicatorColor = primaryColor,
                                unfocusedIndicatorColor = Color.LightGray,
                                cursorColor = primaryColor,
                                focusedTextColor = Color.Black,   // FIXED: Makes typed text solid black
                                unfocusedTextColor = Color.Black  // FIXED: Makes typed text solid black
                            )
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Save Button
                        Button(
                            onClick = {
                                val currentDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
                                val evaluation = Performance(
                                    employeeId = employeeId,
                                    date = currentDate,
                                    qualityScore = qualityScore,
                                    timelinessScore = timelinessScore,
                                    attendanceScore = attendanceScore,
                                    communicationScore = communicationScore,
                                    innovationScore = innovationScore,
                                    overallRating = overallRating,
                                    remarks = remarks
                                )
                                viewModel.addEvaluation(evaluation)
                                onNavigateBack()
                            },
                            modifier = Modifier.fillMaxWidth().height(55.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
                            shape = RoundedCornerShape(16.dp),
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                        ) {
                            Text("Submit Evaluation", fontSize = 16.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun StarRatingRow(label: String, currentRating: Int, onRatingChanged: (Int) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, fontSize = 15.sp, fontWeight = FontWeight.Medium, color = Color.DarkGray)
        Row {
            for (i in 1..5) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Star $i",
                    tint = if (i <= currentRating) Color(0xFFFFC107) else Color.LightGray,
                    modifier = Modifier
                        .size(32.dp)
                        .clickable { onRatingChanged(i) }
                        .padding(4.dp)
                )
            }
        }
    }
}