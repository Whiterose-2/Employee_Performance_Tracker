package com.example.employeeperformancetracker.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    onAdminLoginSuccess: () -> Unit,
    onEmployeeLoginSuccess: () -> Unit // Placeholder for later
) {
    var userId by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    // Toggles between Login and Register modes
    var isRegistering by remember { mutableStateOf(false) }

    // Toggles between Admin and Employee roles
    var isAdminRole by remember { mutableStateOf(true) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PrdBackground)
    ) {
        // --- 1. PREMIUM CURVED BACKGROUND ---
        Canvas(modifier = Modifier.fillMaxWidth().height(400.dp)) {
            val width = size.width
            val height = size.height
            val path = Path().apply {
                moveTo(0f, 0f)
                lineTo(width, 0f)
                lineTo(width, height * 0.6f)
                cubicTo(width * 0.8f, height * 0.9f, width * 0.2f, height * 0.4f, 0f, height * 0.8f)
                close()
            }
            drawPath(path, PrdPrimary)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(80.dp))

            // --- 2. LOGO / BRANDING ---
            Text(
                text = "Performance\nTracker",
                color = Color.White,
                fontSize = 36.sp,
                fontWeight = FontWeight.Black,
                lineHeight = 40.sp,
                modifier = Modifier.align(Alignment.Start)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Sign in to continue",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 16.sp,
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // --- 3. LOGIN CARD ---
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(PrdSurface),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Role Toggle (Admin vs Employee)
                    RoleToggle(isAdmin = isAdminRole, onRoleChange = { isAdminRole = it })

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = if (isRegistering) "Create Account" else "Welcome Back",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // User ID Field
                    OutlinedTextField(
                        value = userId,
                        onValueChange = { userId = it },
                        label = { Text(if (isAdminRole) "Admin ID" else "Employee ID") },
                        leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = PrdPrimary) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true,
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = PrdPrimary
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Password Field
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password") },
                        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = PrdPrimary) },
                        trailingIcon = {
                            val image = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(image, "Toggle password visibility", tint = Color.Gray)
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true,
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = PrdPrimary
                        )
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    // Login/Register Button
                    Button(
                        onClick = {
                            // Simple logic: If Admin is selected, go to Admin Dashboard
                            if (isAdminRole) {
                                onAdminLoginSuccess()
                            } else {
                                onEmployeeLoginSuccess()
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = if (isAdminRole) PrdPrimary else PrdAccent),
                        shape = RoundedCornerShape(16.dp),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                    ) {
                        Text(
                            text = if (isRegistering) "Register" else "Login",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Toggle between Login and Register
            Row(
                modifier = Modifier.clickable { isRegistering = !isRegistering },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isRegistering) "Already have an account? " else "Don't have an account? ",
                    color = Color.DarkGray
                )
                Text(
                    text = if (isRegistering) "Login" else "Register",
                    color = PrdPrimary,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// Custom Toggle Component for Admin/Employee
@Composable
fun RoleToggle(isAdmin: Boolean, onRoleChange: (Boolean) -> Unit) {
    Surface(
        shape = RoundedCornerShape(50),
        color = PrdBackground,
        modifier = Modifier.fillMaxWidth().height(50.dp)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(50))
                    .background(if (isAdmin) PrdPrimary else Color.Transparent)
                    .clickable { onRoleChange(true) },
                contentAlignment = Alignment.Center
            ) {
                Text("Admin", color = if (isAdmin) Color.White else Color.Gray, fontWeight = FontWeight.Bold)
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(50))
                    .background(if (!isAdmin) PrdAccent else Color.Transparent)
                    .clickable { onRoleChange(false) },
                contentAlignment = Alignment.Center
            ) {
                Text("Employee", color = if (!isAdmin) Color.White else Color.Gray, fontWeight = FontWeight.Bold)
            }
        }
    }
}