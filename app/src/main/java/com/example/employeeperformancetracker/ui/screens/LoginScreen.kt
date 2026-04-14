package com.example.employeeperformancetracker.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
    onAdminLoginSuccess: (String, String) -> Unit, // Updated to pass email/pass
    onEmployeeLoginSuccess: (String, String) -> Unit, // Updated to pass email/pass
    onRegisterClick: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var isAdminRole by remember { mutableStateOf(true) }

    val primaryColor = Color(0xFF3949AB)

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFFFAFAFA))) {
        Canvas(modifier = Modifier.fillMaxWidth().height(400.dp)) {
            val path = Path().apply {
                moveTo(0f, 0f)
                lineTo(size.width, 0f)
                lineTo(size.width, size.height * 0.6f)
                cubicTo(size.width * 0.8f, size.height * 0.9f, size.width * 0.2f, size.height * 0.4f, 0f, size.height * 0.8f)
                close()
            }
            drawPath(path, primaryColor)
        }

        Column(modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(modifier = Modifier.height(80.dp))
            Text("Performance\nTracker", color = Color.White, fontSize = 36.sp, fontWeight = FontWeight.Black, lineHeight = 40.sp, modifier = Modifier.align(Alignment.Start))
            Spacer(modifier = Modifier.height(40.dp))

            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), elevation = CardDefaults.cardElevation(8.dp), colors = CardDefaults.cardColors(Color.White)) {
                Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    RoleToggle(isAdmin = isAdminRole, onRoleChange = { isAdminRole = it })
                    Spacer(modifier = Modifier.height(24.dp))
                    Text("Welcome Back", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(24.dp))

                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email Address") },
                        leadingIcon = { Icon(Icons.Default.Email, null, tint = primaryColor) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password") },
                        leadingIcon = { Icon(Icons.Default.Lock, null, tint = primaryColor) },
                        trailingIcon = {
                            val image = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                            IconButton(onClick = { passwordVisible = !passwordVisible }) { Icon(image, null) }
                        },
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
                    )
                    Spacer(modifier = Modifier.height(32.dp))

                    Button(
                        onClick = {
                            if (isAdminRole) onAdminLoginSuccess(email, password)
                            else onEmployeeLoginSuccess(email, password)
                        },
                        modifier = Modifier.fillMaxWidth().height(55.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = if (isAdminRole) primaryColor else Color(0xFF43A047)),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("Login", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Row(modifier = Modifier.clickable { onRegisterClick() }) {
                Text("Don't have an account? ", color = Color.DarkGray)
                Text("Register", color = primaryColor, fontWeight = FontWeight.Bold)
            }
        }
    }
}
@Composable
fun RoleToggle(isAdmin: Boolean, onRoleChange: (Boolean) -> Unit) {
    Surface(
        shape = RoundedCornerShape(50),
        color = Color(0xFFFAFAFA),
        modifier = Modifier.fillMaxWidth().height(50.dp)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(50))
                    .background(if (isAdmin) Color(0xFF3949AB) else Color.Transparent)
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
                    .background(if (!isAdmin) Color(0xFF43A047) else Color.Transparent)
                    .clickable { onRoleChange(false) },
                contentAlignment = Alignment.Center
            ) {
                Text("Employee", color = if (!isAdmin) Color.White else Color.Gray, fontWeight = FontWeight.Bold)
            }
        }
    }
}
