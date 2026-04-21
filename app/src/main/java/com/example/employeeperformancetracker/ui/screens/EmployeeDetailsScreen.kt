package com.example.employeeperformancetracker.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.employeeperformancetracker.ui.EmployeeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeDetailsScreen(
    employeeId: String, // UPDATED: Int to String
    viewModel: EmployeeViewModel,
    onNavigateBack: () -> Unit,
    onAssignTaskClick: (String) -> Unit, // UPDATED: Int to String
    onEvaluateClick: (String) -> Unit // UPDATED: Int to String
) {
    // UPDATED: viewModel method calls to use String ID
    val employee by viewModel.getEmployeeById(employeeId).collectAsState(initial = null)

    // Note: Ensure these methods exist in your ViewModel or Repository taking String IDs
    val tasks by viewModel.getTasksForEmployee(employeeId).collectAsState(initial = emptyList())
    val evaluations by viewModel.getEvaluationsForEmployee(employeeId).collectAsState(initial = emptyList())

    // Dialog States for Update & Delete
    var showDeleteConfirm by remember { mutableStateOf(false) }
    var showEditDialog by remember { mutableStateOf(false) }

    // Edit States
    var editName by remember(employee) { mutableStateOf(employee?.name ?: "") }
    var editRole by remember(employee) { mutableStateOf(employee?.role ?: "") }
    var editDept by remember(employee) { mutableStateOf(employee?.department ?: "") }

    val primaryColor = Color(0xFF3949AB)
    val backgroundColor = Color(0xFFFAFAFA)
    val accentGreen = Color(0xFF43A047)
    val alertRed = Color(0xFFF44336)

    if (employee == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = primaryColor)
        }
        return
    }

    // --- DELETE CONFIRMATION DIALOG ---
    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text("Delete Employee?", fontWeight = FontWeight.Bold) },
            text = { Text("Are you sure you want to remove ${employee!!.name}? This action cannot be undone.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deleteEmployee(employee!!)
                        showDeleteConfirm = false
                        onNavigateBack() // Go back to list after deleting
                    }
                ) { Text("Delete", color = alertRed, fontWeight = FontWeight.Bold) }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) { Text("Cancel", color = Color.Gray) }
            }
        )
    }

    // --- EDIT EMPLOYEE DIALOG ---
    if (showEditDialog) {
        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text("Edit Employee", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = editName, onValueChange = { editName = it }, label = { Text("Name") })
                    OutlinedTextField(value = editRole, onValueChange = { editRole = it }, label = { Text("Role") })
                    OutlinedTextField(value = editDept, onValueChange = { editDept = it }, label = { Text("Department") })
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.updateEmployee(employee!!.copy(name = editName, role = editRole, department = editDept))
                        showEditDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = primaryColor)
                ) { Text("Save Changes") }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) { Text("Cancel", color = Color.Gray) }
            }
        )
    }

    Box(modifier = Modifier.fillMaxSize().background(backgroundColor)) {
        Box(modifier = Modifier.fillMaxWidth().height(220.dp).background(color = primaryColor, shape = RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp)))

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = { Text("Profile", color = Color.White, fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = onNavigateBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White) }
                    },
                    actions = {
                        IconButton(onClick = { showEditDialog = true }) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit", tint = Color.White)
                        }
                        IconButton(onClick = { showDeleteConfirm = true }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.White.copy(alpha = 0.8f))
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            }
        ) { paddingValues ->

            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(paddingValues).padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // PROFILE CARD
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)) {
                        Column(modifier = Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(modifier = Modifier.size(80.dp).clip(CircleShape).background(primaryColor.copy(alpha = 0.1f)), contentAlignment = Alignment.Center) {
                                Text(employee!!.name.take(1), fontSize = 36.sp, fontWeight = FontWeight.Black, color = primaryColor)
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(employee!!.name, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = Color.Black)
                            Text(employee!!.role, fontSize = 16.sp, color = primaryColor, fontWeight = FontWeight.Medium)
                            Text(employee!!.department, fontSize = 14.sp, color = Color.Gray)
                        }
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        Button(onClick = { onAssignTaskClick(employeeId) }, modifier = Modifier.weight(1f).height(50.dp), colors = ButtonDefaults.buttonColors(containerColor = primaryColor), shape = RoundedCornerShape(12.dp)) {
                            Text("Assign Task", fontWeight = FontWeight.Bold)
                        }
                        Button(onClick = { onEvaluateClick(employeeId) }, modifier = Modifier.weight(1f).height(50.dp), colors = ButtonDefaults.buttonColors(containerColor = accentGreen), shape = RoundedCornerShape(12.dp)) {
                            Text("Evaluate", fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(modifier = Modifier.height(32.dp))
                }

                // TASKS SECTION
                item {
                    Text("Assigned Tasks", fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp))
                    if (tasks.isEmpty()) {
                        Text("No tasks assigned yet.", color = Color.Gray, modifier = Modifier.padding(bottom = 24.dp))
                    }
                }
                items(tasks) { task ->
                    Card(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp), colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(2.dp)) {
                        Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(task.taskDescription, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                                Text("Due: ${task.dueDate}", fontSize = 12.sp, color = Color.Gray)
                            }
                            IconButton(onClick = { viewModel.deleteTask(task) }) {
                                Icon(Icons.Default.DeleteOutline, contentDescription = "Delete Task", tint = alertRed)
                            }
                        }
                    }
                }

                // EVALUATIONS SECTION
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Performance History", fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp))
                    if (evaluations.isEmpty()) {
                        Text("No evaluations yet.", color = Color.Gray, modifier = Modifier.padding(bottom = 24.dp))
                    }
                }
                items(evaluations) { eval ->
                    Card(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp), colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(2.dp)) {
                        Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Column {
                                Text("Score: ${eval.rating} ★", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = accentGreen)
                                Text("Month: ${eval.month}", fontSize = 12.sp, color = Color.Gray)
                            }
                            Text(if (eval.rating >= 4.0) "Excellent" else "Needs Review", fontWeight = FontWeight.Bold, color = primaryColor)
                        }
                    }
                }
                item { Spacer(modifier = Modifier.height(40.dp)) }
            }
        }
    }
}