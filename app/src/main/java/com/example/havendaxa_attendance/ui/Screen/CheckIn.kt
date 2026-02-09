package com.example.havendaxa_attendance.ui.Screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.havendaxa_attendance.R


@Preview(showBackground = true)
@Composable
fun Checkin(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F8F8))
            .verticalScroll(rememberScrollState())
    ) {

        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp)) // clip FIRST
                .background(Color(0xFF01567C)) // then background
                .padding(16.dp)
        ) {
            Row(

                modifier = Modifier.align(Alignment.TopStart),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {

                    Text(
                        text = "Hey Bittu kumar!",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Mark your attendance",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 14.sp
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                Image(
                    painter = painterResource(id = R.drawable.havendaxa), // Replace with actual image
                    contentDescription = "Profile",
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(Color.Gray)
                )
            }
        }
            WorkStatusCard(navController)
        // Main Card
//        Card(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(horizontal = 26.dp)
//                .offset(y = (-70).dp),
//            shape = RoundedCornerShape(20.dp),
//            elevation = CardDefaults.cardElevation(8.dp),
//            colors = CardDefaults.cardColors(Color.White)
//        ) {
//            Column(
//                modifier = Modifier.padding(16.dp),
//                horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//                // Toggle Buttons
//                Row(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(vertical = 8.dp),
//                    horizontalArrangement = Arrangement.Center
//                ) {
//                    FilterChip(selected = true, onClick = {}, label = { Text("Office") })
//                    Spacer(modifier = Modifier.width(8.dp))
//                    FilterChip(selected = false, onClick = {}, label = { Text("Home") })
//                }
//
//                Text(
//                    text = "10:16:35 AM",
//                    fontSize = 28.sp,
//                    fontWeight = FontWeight.Bold
//                )
//                Text(text = "March 29, 2025 - Saturday", fontSize = 14.sp)
//
//                Row(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(top = 16.dp),
//                    horizontalArrangement = Arrangement.SpaceEvenly
//                ) {
//                    CircleButton("Check In", Color(0xFF01567C))
//                    CircleButton("Apply Leave", Color(0xFF01567C))
//                }
//
//                Text(
//                    text = "Check in and get started on your successful day.",
//                    fontSize = 12.sp,
//                    color = Color.Gray,
//                    modifier = Modifier.padding(top = 12.dp)
//                )
//            }
//        }

        // Attendance Summary
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 26.dp)
                .offset(y = (-40).dp)

            ,
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(4.dp),
            colors = CardDefaults.cardColors(Color.White)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Attendance", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = "Summary", color = Color.Gray, fontSize = 12.sp)

                Spacer(modifier = Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    SummaryBox("19", "Present Days", Color(0xFFE9E8FD))
                    SummaryBox("04", "Absent Days", Color(0xFFE6F2F9))
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    SummaryBox("05", "Late In", Color(0xFFFFE6E6))
                    SummaryBox("01", "Total Leaves", Color(0xFFFFF3D6))
                }
            }
        }


        // Bottom Nav
//        BottomNavigationBar()
    }
}
@Composable
fun WorkStatusCard(navController: NavController) {
    val backgroundColor = Color(0xFFF8F9FB)
    val darkText = Color(0xFF121212)
    val lightGray = Color(0xFFB0B0B0)
    val primaryBlue = Color(0xFF01567C)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 26.dp)
            .offset(y = (-70).dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(Color.White)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Work Type Tabs
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Office",
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(primaryBlue)
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Home",
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(Color.Transparent)
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    color = lightGray,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Time Display
            Text(
                text = "11:15:16 AM",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = darkText
            )

            Text(
                text = "March 29, 2025 - Saturday",
                fontSize = 14.sp,
                color = lightGray
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = {
                        navController.navigate("check out")
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, primaryBlue)
                ) {
                    Text(text = "Check Out", color = primaryBlue)
                }

                Button(
                    onClick = {
                       navController.navigate("break time")
                              },
                    colors = ButtonDefaults.buttonColors(containerColor = primaryBlue)
                ) {
                    Text(text = "Take A Break", color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Timeline check-in/check-out
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                val times = listOf(
                    "09:58 AM" to "check in",
                    "11:02 AM" to "check out",
                    "11:14 AM" to "check in",
                    "07:03 PM" to "check out"
                )

                times.forEach { (time, label) ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.AccessTime,
                            contentDescription = null,
                            tint = primaryBlue,
                            modifier = Modifier.size(24.dp)
                        )
                        Text(text = time, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text(text = label, fontSize = 10.sp, color = lightGray)
                    }
                }
            }
        }
    }
}
