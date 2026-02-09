package com.example.havendaxa_attendance.ui.Screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import androidx.compose.material3.Divider
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.havendaxa_attendance.R


@Preview(showBackground = true)
@Composable
fun TakeBreak(modifier: Modifier = Modifier) {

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
        BreakTimeCard()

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
                .offset(y = (-40).dp),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(4.dp),
            colors = CardDefaults.cardColors(Color.White)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Attendance", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = "Summary", color = Color.Gray, fontSize = 12.sp)

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SummaryBox("19", "Present Days", Color(0xFFE9E8FD))
                    SummaryBox("04", "Absent Days", Color(0xFFE6F2F9))
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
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
fun BreakTimeCard() {
    val times = listOf(
        "09:58 AM" to "check in",
        "11:02 AM" to "check out",
        "11:14 AM" to "check in",
        "07:03 PM" to "check out"
    )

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
            Text(
                text = "It’s Your Break Time!",
                color = Color.Gray,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Cup Illustration - You can use painterResource or any image loader
            Image(
                painter = painterResource(id = R.drawable.cupp), // Replace with your image
                contentDescription = null,
                modifier = Modifier.size(100.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "00:15:30",
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
            )

            Text(
                buildAnnotatedString {
                    append("Your break time start from ")
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                        append("11:00 PM")
                    }
                },
                fontSize = 14.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(24.dp))

            // End Break Button
            OutlinedButton(
                onClick = { /* handle end break */ },
                border = BorderStroke(1.dp, Color(0xFF01567C)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF01567C))
            ) {
                Text(text = "End Your Brake") // Keeping typo as-is to match image
            }

            Spacer(modifier = Modifier.height(24.dp))

            Divider()

            Spacer(modifier = Modifier.height(16.dp))

            // LazyRow for check-in/out times
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) {
                items(times) { (time, label) ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(horizontal = 12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.AccessTime,
                            contentDescription = null,
                            tint = Color(0xFF01567C),
                            modifier = Modifier.size(24.dp)
                        )
                        Text(
                            text = time,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = label,
                            fontSize = 10.sp,
                            color = Color.Gray
                        )
                    }
                }
            }
        }
    }
}

