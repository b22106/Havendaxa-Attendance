package com.example.havendaxa_attendance.Model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

//data class AttendanceRecord(
//    val date: String, // e.g., "01 Mar"
//    val day: String,  // e.g., "Sat"
//    val entries: List<CheckEntry>,
//    val totalHours: String // e.g., "08:01 hrs"
//)

data class CheckEntry(
    val time: String,     // "09:58 AM"
    val type: String      // "check in" or "check out"
)
data class AttendanceEntry(
    val time: String,
    val type: String // "check in" or "check out"
)
data class AttendanceRecord(
    val label: String, // "check in", "check out", or "total hours"
    val icon: ImageVector,
    val time: String
)

data class LeaveData(
    val date: String,
    val leaveType: String,
    val status: String,
    val statusColor: Color
)
