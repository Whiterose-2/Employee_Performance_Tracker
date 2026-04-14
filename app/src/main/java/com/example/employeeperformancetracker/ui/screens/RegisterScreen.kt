package com.example.employeeperformancetracker.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    isLoading: Boolean,
    onRegisterClick: (String, String, String, String, String) -> Unit,
    onBackToLogin: () -> Unit
) {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var mobile by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    var expanded by remember { mutableStateOf(false) }
    val roles = listOf("Admin", "Manager", "Team Lead", "Employee", "HR", "Intern")
    var selectedRole by remember { mutableStateOf(roles[0]) }

    val primaryIndigo = Color(0xFF3949AB)
    val pureBlack = Color(0xFF000000)
    val pureWhite = Color(0xFFFFFFFF)

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFFFAFAFA))) {
        Canvas(modifier = Modifier.fillMaxWidth().height(260.dp)) {
            val path = Path().apply {
                moveTo(0f, 0f)
                lineTo(size.width, 0f)
                lineTo(size.width, size.height * 0.6f)
                cubicTo(size.width * 0.8f, size.height * 0.9f, size.width * 0.2f, size.height * 0.4f, 0f, size.height * 0.8f)
                close()
            }
            drawPath(path, primaryIndigo)
        }

        Column(modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp).verticalScroll(rememberScrollState())) {
            Spacer(modifier = Modifier.height(60.dp))
            Text("Create Account", color = pureWhite, fontSize = 36.sp, fontWeight = FontWeight.Black)
            Spacer(modifier = Modifier.height(30.dp))

            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(pureWhite), elevation = CardDefaults.cardElevation(8.dp)) {
                Column(modifier = Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {

                    RegisterField(fullName, { fullName = it }, "Full Name", Icons.Default.Person, primaryIndigo, pureBlack)
                    RegisterField(email, { email = it }, "Email Address", Icons.Default.Email, primaryIndigo, pureBlack)
                    RegisterField(mobile, { mobile = it }, "Mobile Number", Icons.Default.Phone, primaryIndigo, pureBlack)

                    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
                        OutlinedTextField(
                            value = selectedRole,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Select Role", color = pureBlack) },
                            textStyle = TextStyle(color = pureBlack, fontWeight = FontWeight.Bold),
                            leadingIcon = { Icon(Icons.Default.Work, null, tint = primaryIndigo) },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                            modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable).fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = primaryIndigo,
                                unfocusedBorderColor = pureBlack,
                                focusedTextColor = pureBlack,
                                unfocusedTextColor = pureBlack,
                                focusedContainerColor = pureWhite,
                                unfocusedContainerColor = pureWhite
                            )
                        )
                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false },
                            modifier = Modifier.background(pureWhite)
                        ) {
                            roles.forEach { role ->
                                DropdownMenuItem(
                                    text = { Text(role, color = pureBlack, fontWeight = FontWeight.Bold) },
                                    onClick = { selectedRole = role; expanded = false },
                                    modifier = Modifier.background(pureWhite)
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password", color = pureBlack) },
                        textStyle = TextStyle(color = pureBlack),
                        leadingIcon = { Icon(Icons.Default.Lock, null, tint = primaryIndigo) },
                        trailingIcon = {
                            val image = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                            IconButton(onClick = { passwordVisible = !passwordVisible }) { Icon(image, null, tint = pureBlack) }
                        },
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = primaryIndigo,
                            unfocusedBorderColor = pureBlack,
                            focusedTextColor = pureBlack,
                            unfocusedTextColor = pureBlack,
                            focusedContainerColor = pureWhite,
                            unfocusedContainerColor = pureWhite
                        )
                    )

                    Button(
                        onClick = { onRegisterClick(fullName, email, mobile, selectedRole, password) },
                        modifier = Modifier.fillMaxWidth().height(55.dp),
                        enabled = !isLoading,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = primaryIndigo,
                            disabledContainerColor = primaryIndigo
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(color = pureWhite, modifier = Modifier.size(24.dp), strokeWidth = 3.dp)
                        } else {
                            Text("Register Now", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = pureWhite)
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text("Back to Login", color = pureBlack, fontWeight = FontWeight.Bold, modifier = Modifier.align(Alignment.CenterHorizontally).clickable { onBackToLogin() })
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
fun RegisterField(value: String, onValueChange: (String) -> Unit, label: String, icon: ImageVector, primaryColor: Color, blackColor: Color) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, color = blackColor, fontWeight = FontWeight.Bold) },
        textStyle = TextStyle(color = blackColor, fontWeight = FontWeight.Medium),
        leadingIcon = { Icon(icon, null, tint = primaryColor) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = primaryColor,
            unfocusedBorderColor = blackColor,
            focusedTextColor = blackColor,
            unfocusedTextColor = blackColor,
            focusedLabelColor = blackColor,
            unfocusedLabelColor = blackColor,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White
        )
    )
}