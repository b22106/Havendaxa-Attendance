package com.example.havendaxa_attendance.ui.Screen


import android.util.Log
import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BeachAccess
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.InsertChart
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.havendaxa_attendance.SharePrefrence.PreferenceManager


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CircleButton(text: String, color: Color, navController: NavController?) {
    // <-- ensure this is correct
    Box(
        modifier = Modifier
            .size(110.dp)
            .clip(CircleShape)
            .background(color)
            .border(7.dp, Color(0xFFDCE3E8), CircleShape)
            .clickable {
                when (text.lowercase()) {
                    "expenses" -> navController?.navigate("Expenses")
                    "schedule" -> navController?.navigate("Schedule Meeting")
                    // Add more cases if needed
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
        )
    }
}

@Composable
fun SummaryBox(count: String, label: String, bgColor: Color) {
    Column(
        modifier = Modifier
            .size(width = 150.dp, height = 80.dp)
            .padding(4.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .padding(12.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = count, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Text(text = label, fontSize = 12.sp, color = Color.DarkGray)
    }
}


@Composable
fun BottomNavigationBar() {
    NavigationBar {
        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") }
        )
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.CalendarToday, contentDescription = "Attendance") },
            label = { Text("Attendance") }
        )
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Receipt, contentDescription = "Salary") },
            label = { Text("Salary Slip") }
        )
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.BeachAccess, contentDescription = "Leave") },
            label = { Text("Leave") }
        )
    }
}

@Composable
fun BottomNavigationBar(navController: NavController) {
    val context = LocalContext.current
    val sharedPreference = remember { PreferenceManager(context) }

    val empId = remember { mutableStateOf("") }
    val name = remember { mutableStateOf("") }
   // val department = remember { mutableStateOf("") }
    val department = sharedPreference.getString("department", "") ?: ""

    LaunchedEffect(Unit) {
        empId.value = sharedPreference.getString("empid", "") ?: ""
        name.value = sharedPreference.getString("name", "") ?: ""
       // department = sharedPreference.getString("department", "") ?: ""
    }

    val items = remember {
        mutableListOf(
            BottomNavItem("Home", Icons.Default.Home),
            BottomNavItem("Attendance", Icons.Default.CalendarToday),
            BottomNavItem("Setting", Icons.Default.Person)
        ).apply {
            if (department == "IT") {
                add(BottomNavItem("Operation", Icons.Default.Receipt)) // आप चाहो तो icon बदल सकते हो
            } else {
                add(BottomNavItem("Sales", Icons.Default.InsertChart))
            }
        }
    }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, end = 12.dp, bottom = 12.dp) // ⬅️ Margin added here
            .height(70.dp),
        color = Color.White.copy(alpha = 0.95f),
        tonalElevation = 12.dp,
        shape = RoundedCornerShape(20.dp),
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { item ->
                val selected = currentRoute == item.route
                val scale by animateFloatAsState(
                    targetValue = if (selected) 1.2f else 1f,
                    label = ""
                )
                val color by animateColorAsState(
                    targetValue = if (selected) Color((0xFF01567C)) else Color.Gray,
                    label = ""
                )

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            if (selected) color.copy(alpha = 0.1f) else Color.Transparent
                        )
                        .clickable {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                        .padding(vertical = 6.dp)
                        .scale(scale)
                ) {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.route,
                        tint = color,
                        modifier = Modifier.size(24.dp)
                    )
                    Text(
                        text = item.route.replaceFirstChar { it.uppercase() },
                        color = color,
                        fontSize = 10.sp
                    )
                }
            }
        }
    }
}

data class BottomNavItem(val route: String, val icon: ImageVector)



