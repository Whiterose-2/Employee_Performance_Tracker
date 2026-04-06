package com.example.employeeperformancetracker.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// --- Final PRD Color Palette ---
val PrdAlert = Color(0xFFF44336)
val PrdSurface = Color(0xFFFFFFFF)

@Composable
fun DashboardScreen() {
    Scaffold(
        bottomBar = { CustomBottomNav() }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(PrdBackground)
                .padding(padding)
        ) {
            // --- 1. THE HEADER (Extended for more overlap) ---
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp) // Taller to accommodate the massive data cards
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val width = size.width
                        val height = size.height

                        val path1 = Path().apply {
                            moveTo(0f, 0f)
                            lineTo(width, 0f)
                            lineTo(width, height * 0.7f)
                            cubicTo(width * 0.7f, height * 0.9f, width * 0.3f, height * 0.6f, 0f, height * 0.8f)
                            close()
                        }
                        drawPath(path1, PrdPrimary.copy(alpha = 0.7f))

                        val path2 = Path().apply {
                            moveTo(0f, 0f)
                            lineTo(width, 0f)
                            lineTo(width, height * 0.6f)
                            cubicTo(width * 0.75f, height * 0.75f, width * 0.25f, height * 0.95f, 0f, height * 0.7f)
                            close()
                        }
                        drawPath(path2, PrdPrimary)
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 24.dp, vertical = 40.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("Analytics Dashboard", color = Color.White.copy(alpha = 0.8f), fontSize = 16.sp)
                                Text("Company\nOverview", color = Color.White, fontSize = 36.sp, fontWeight = FontWeight.Black, lineHeight = 38.sp)
                            }
                            IconButton(onClick = {}, modifier = Modifier.background(Color.White.copy(alpha = 0.2f), CircleShape).size(48.dp)) {
                                Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.White, modifier = Modifier.size(28.dp))
                            }
                        }

                        // Subtle background sparkline
                        Canvas(modifier = Modifier.fillMaxWidth().height(40.dp).padding(top = 16.dp)) {
                            val path = Path().apply {
                                moveTo(0f, size.height)
                                cubicTo(size.width * 0.2f, size.height * 0.2f, size.width * 0.4f, size.height * 0.9f, size.width * 0.6f, size.height * 0.4f)
                                cubicTo(size.width * 0.8f, size.height * 0.1f, size.width, size.height * 0.5f, size.width, size.height * 0.2f)
                            }
                            drawPath(path, Color.White.copy(alpha = 0.4f), style = Stroke(width = 3.dp.toPx()))
                        }
                    }
                }
            }

            // --- 2. HIGH DENSITY DATA GRID (Floating over the curves) ---
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                        .offset(y = (-60).dp) // Aggressive overlap for that premium layered look
                ) {
                    // NEW: Primary Task Progress Card
                    TaskProgressCard()

                    Spacer(modifier = Modifier.height(16.dp))

                    // 2x2 Grid for detailed metrics
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        StatCardPro(Modifier.weight(1f), "Total Staff", "124", "+12%", Icons.Default.Groups, PrdPrimary)
                        StatCardPro(Modifier.weight(1f), "Avg Score", "4.8", "+0.3", Icons.Default.AutoGraph, PrdAccent)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        StatCardPro(Modifier.weight(1f), "Tasks Done", "842", "This Month", Icons.Default.CheckCircle, PrdAccent)
                        StatCardPro(Modifier.weight(1f), "Pending", "28", "Needs Review", Icons.Default.Warning, PrdAlert)
                    }
                }
            }

            // --- 3. TOP PERFORMERS ---
            item {
                Text(
                    text = "Top Talent",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.Black,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                )
            }

            items(listOf(
                Performer("Vanol Sanjay", "Lead Developer", 4.9f),
                Performer("Sarah Chen", "Product Designer", 4.7f),
                Performer("Marcus Wright", "QA Engineer", 4.5f)
            )) { person ->
                DetailedPerformerCard(person)
            }

            item { Spacer(modifier = Modifier.height(40.dp)) }
        }
    }
}

// --- THE NEW PROGRESS WIDGET ---
@Composable
fun TaskProgressCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(12.dp), // Deep shadow
        colors = CardDefaults.cardColors(PrdSurface),
        shape = RoundedCornerShape(24.dp)
    ) {
        Row(
            modifier = Modifier.padding(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Weekly Sprint", fontWeight = FontWeight.Bold, color = Color.Gray, fontSize = 14.sp)
                Spacer(Modifier.height(4.dp))
                Text("142 / 170", fontWeight = FontWeight.Black, fontSize = 32.sp, color = Color.Black)
                Text("Tasks Completed", fontSize = 14.sp, color = PrdPrimary, fontWeight = FontWeight.Bold)
            }

            // Overlapping Circular Progress Rings
            Box(contentAlignment = Alignment.Center) {
                CircularProgressIndicator(
                    progress = 1f,
                    color = PrdBackground,
                    strokeWidth = 8.dp,
                    modifier = Modifier.size(80.dp)
                )
                CircularProgressIndicator(
                    progress = 0.83f, // 83% completion rate
                    color = PrdAccent,
                    strokeWidth = 8.dp,
                    strokeCap = StrokeCap.Round,
                    modifier = Modifier.size(80.dp)
                )
                Text("83%", fontWeight = FontWeight.Black, fontSize = 18.sp, color = Color.Black)
            }
        }
    }
}

@Composable
fun StatCardPro(modifier: Modifier, title: String, value: String, trend: String, icon: ImageVector, color: Color) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(PrdSurface),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(Modifier.padding(20.dp)) {
            Icon(icon, null, tint = color, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.height(16.dp))
            Text(value, fontSize = 32.sp, fontWeight = FontWeight.Black, color = Color.Black)
            Text(title, fontSize = 14.sp, color = Color.DarkGray, fontWeight = FontWeight.Bold)
            Text(trend, fontSize = 12.sp, color = color, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(top = 4.dp))
        }
    }
}

data class Performer(val name: String, val role: String, val score: Float)

@Composable
fun DetailedPerformerCard(person: Performer) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 10.dp),
        colors = CardDefaults.cardColors(PrdSurface),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(60.dp).clip(CircleShape).background(PrdPrimary.copy(0.15f)), Alignment.Center) {
                Text(person.name.take(1), fontWeight = FontWeight.Black, color = PrdPrimary, fontSize = 24.sp)
            }
            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) {
                Text(person.name, fontWeight = FontWeight.Black, fontSize = 20.sp, color = Color.Black)
                Text(person.role, fontSize = 14.sp, color = Color.DarkGray)

                LinearProgressIndicator(
                    progress = person.score / 5f,
                    modifier = Modifier.padding(top = 10.dp).fillMaxWidth().height(6.dp).clip(CircleShape),
                    color = PrdAccent,
                    trackColor = PrdAccent.copy(0.15f),
                    strokeCap = StrokeCap.Round
                )
            }
            Text("${person.score}", fontWeight = FontWeight.Black, color = PrdAccent, fontSize = 20.sp, modifier = Modifier.padding(start = 16.dp))
        }
    }
}

@Composable
fun CustomBottomNav() {
    Surface(
        color = Color.White,
        modifier = Modifier.fillMaxWidth(),
        shadowElevation = 24.dp
    ) {
        Row(Modifier.padding(vertical = 16.dp).navigationBarsPadding(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Icon(Icons.Default.Dashboard, null, tint = PrdPrimary, modifier = Modifier.size(28.dp))
            Icon(Icons.Default.People, null, tint = Color.LightGray, modifier = Modifier.size(28.dp))
            Icon(Icons.Default.BarChart, null, tint = Color.LightGray, modifier = Modifier.size(28.dp))
            Icon(Icons.Default.Settings, null, tint = Color.LightGray, modifier = Modifier.size(28.dp))
        }
    }
}