package com.example.employeeperformancetracker.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.employeeperformancetracker.data.Task
import com.example.employeeperformancetracker.data.Performance
import com.example.employeeperformancetracker.ui.EmployeeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeDetailsScreen(
    employeeId: Int,
    viewModel: EmployeeViewModel,
    onNavigateBack: () -> Unit,
    onAssignTaskClick: (Int) -> Unit, // Will use this later
    onEvaluateClick: (Int) -> Unit    // Will use this later
) {
    // Collect the specific employee, their tasks, and their evaluations
    val employee by viewModel.getEmployeeById(employeeId).collectAsState(initial = null)
    val tasks by viewModel.getTasksForEmployee(employeeId).collectAsState(initial = emptyList())
    val evaluations by viewModel.getEvaluationsForEmployee(employeeId).collectAsState(initial = emptyList())

    val primaryColor = Color(0xFF3949AB) // Indigo
    val backgroundColor = Color(0xFFFAFAFA) // Light Gray
    val accentGreen = Color(0xFF43A047)
    val alertRed = Color(0xFFF44336)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {
        // 1. Decorative Curved Top Background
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
                    title = { Text("Employee Profile", color = Color.White, fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = onNavigateBack) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            }
        ) { paddingValues ->

            // If employee is null (still loading), show a loader
            if (employee == null) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = primaryColor)
                }
            } else {
                val emp = employee!! // Safe to unwrap now

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(horizontal = 20.dp)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(16.dp))

                    // 2. Main Profile Card (Overlapping the header)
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
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Big Initials Avatar
                            Box(
                                modifier = Modifier
                                    .size(80.dp)
                                    .clip(CircleShape)
                                    .background(primaryColor.copy(alpha = 0.1f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = emp.name.take(1).uppercase(),
                                    fontSize = 32.sp,
                                    fontWeight = FontWeight.Black,
                                    color = primaryColor
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(text = emp.name, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = Color.Black)
                            Text(text = emp.role, fontSize = 16.sp, color = Color.DarkGray, fontWeight = FontWeight.Medium)

                            Spacer(modifier = Modifier.height(16.dp))
                            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
                            Spacer(modifier = Modifier.height(16.dp))

                            // Contact Info Row
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Column {
                                    ProfileInfoItem(icon = Icons.Default.Home, label = emp.department)
                                    Spacer(modifier = Modifier.height(8.dp))
                                    ProfileInfoItem(icon = Icons.Default.DateRange, label = "Joined: ${emp.joiningDate}")
                                }
                                Column {
                                    ProfileInfoItem(icon = Icons.Default.Email, label = emp.email)
                                    Spacer(modifier = Modifier.height(8.dp))
                                    ProfileInfoItem(icon = Icons.Default.Phone, label = emp.contact)
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // 3. Action Buttons Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Button(
                            onClick = { onAssignTaskClick(emp.id) },
                            modifier = Modifier.weight(1f).height(50.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Assign Task")
                        }

                        Button(
                            onClick = { onEvaluateClick(emp.id) },
                            modifier = Modifier.weight(1f).height(50.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = accentGreen),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.Star, contentDescription = null, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Evaluate")
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // 4. Tasks Section
                    SectionHeader(title = "Assigned Tasks (${tasks.size})", icon = Icons.Default.CheckCircle)
                    if (tasks.isEmpty()) {
                        EmptyStateMessage("No tasks assigned yet.")
                    } else {
                        tasks.forEach { task ->
                            TaskItemCard(task = task, primaryColor = primaryColor, accentGreen = accentGreen)
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // 5. Performance Reviews Section
                    SectionHeader(title = "Performance Reviews (${evaluations.size})", icon = Icons.Default.Star)
                    if (evaluations.isEmpty()) {
                        EmptyStateMessage("No evaluations found.")
                    } else {
                        evaluations.forEach { review ->
                            PerformanceItemCard(review = review, primaryColor = primaryColor)
                        }
                    }

                    Spacer(modifier = Modifier.height(40.dp))
                }
            }
        }
    }
}

// --- Helper Composables to keep the main code clean ---

@Composable
fun ProfileInfoItem(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = label, fontSize = 13.sp, color = Color.DarkGray)
    }
}

@Composable
fun SectionHeader(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = Color(0xFF3949AB), modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black)
    }
}

@Composable
fun EmptyStateMessage(message: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Text(
            text = message,
            color = Color.Gray,
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun TaskItemCard(task: Task, primaryColor: Color, accentGreen: Color) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = task.description, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                Text(text = "Deadline: ${task.deadline}", fontSize = 12.sp, color = Color.Gray)
            }

            // Status Badge
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (task.status == "Completed") accentGreen.copy(alpha = 0.1f) else primaryColor.copy(alpha = 0.1f),
            ) {
                Text(
                    text = task.status,
                    color = if (task.status == "Completed") accentGreen else primaryColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
fun PerformanceItemCard(review: Performance, primaryColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = "Date: ${review.date}", fontSize = 14.sp, color = Color.Gray)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFC107), modifier = Modifier.size(16.dp))
                    Text(text = " ${review.overallRating}/5", fontWeight = FontWeight.Bold)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Remarks: ${review.remarks}", fontSize = 14.sp, color = Color.DarkGray)
        }
    }
}