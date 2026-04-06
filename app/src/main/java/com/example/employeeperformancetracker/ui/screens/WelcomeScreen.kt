package com.example.employeeperformancetracker.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val PrdBackground = Color(0xFFFAFAFA)
val PrdPrimary = Color(0xFF3949AB)
val PrdAccent = Color(0xFF43A047)

@Composable
fun WelcomeScreen(
    onLoginClick: () -> Unit,
    onAdminClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PrdBackground)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            val path1 = Path().apply {
                moveTo(0f, 0f)
                lineTo(width, 0f)
                lineTo(width, height * 0.25f)
                cubicTo(width * 0.75f, height * 0.35f, width * 0.25f, height * 0.15f, 0f, height * 0.3f)
                close()
            }
            drawPath(path1, PrdPrimary.copy(alpha = 0.6f))

            val path2 = Path().apply {
                moveTo(0f, 0f)
                lineTo(width * 0.8f, 0f)
                cubicTo(width * 0.8f, height * 0.15f, width * 0.4f, height * 0.22f, 0f, height * 0.25f)
                close()
            }
            drawPath(path2, PrdPrimary)

            val path3 = Path().apply {
                moveTo(0f, height)
                lineTo(width, height)
                lineTo(width, height * 0.85f)
                cubicTo(width * 0.7f, height * 0.75f, width * 0.3f, height * 0.95f, 0f, height * 0.85f)
                close()
            }
            drawPath(path3, PrdAccent.copy(alpha = 0.85f))

            drawCircle(color = PrdAccent.copy(alpha = 0.3f), radius = 70f, center = Offset(width * 0.85f, height * 0.45f))
            drawCircle(color = PrdPrimary.copy(alpha = 0.15f), radius = 40f, center = Offset(width * 0.15f, height * 0.65f))
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp)
        ) {
            // --- TOP HEADER ---
            Spacer(modifier = Modifier.height(80.dp)) // Pushed down to clear the camera cutout cleanly
            Text(
                text = "Smart Workforce",
                fontSize = 42.sp, // Cranked up from 20.sp to make it an actual logo
                fontWeight = FontWeight.Black,
                color = Color.White,
                letterSpacing = 1.5.sp
            )
            Text(
                text = "Performance Tracker",
                fontSize = 25.sp, // Cranked up from 14.sp
                color = Color.White.copy(alpha = 0.9f),
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(top = 4.dp) // Added slight spacing between the titles
            )

            // --- THE VOID FILLER ---
            // This inner column grabs ALL the empty space between the header and buttons
            // and vertically centers the massive text right in the middle of it.
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Welcome\nAboard!",
                    fontSize = 55.sp, // MASSIVE FONT SIZE
                    fontWeight = FontWeight.Black,
                    color = PrdPrimary,
                    lineHeight = 55.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Manage your team, track employee performance, and boost productivity all in one beautifully simple place.",
                    fontSize = 26.sp, // Larger, wider subtitle to fill the horizontal space
                    color = Color.DarkGray,
                    lineHeight = 30.sp,
                    modifier = Modifier.padding(end = 8.dp)
                )
            }

            // --- BOTTOM BUTTONS ---
            Button(
                onClick = onLoginClick,
                modifier = Modifier.fillMaxWidth().height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrdPrimary),
                shape = RoundedCornerShape(30.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp, pressedElevation = 2.dp)
            ) {
                Text(text = "Employee Login", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedButton(
                onClick = onAdminClick,
                modifier = Modifier.fillMaxWidth().height(60.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = PrdAccent, containerColor = PrdBackground),
                shape = RoundedCornerShape(30.dp),
                border = BorderStroke(2.dp, PrdAccent),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Text(text = "Continue as Admin", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(70.dp))
        }
    }
}