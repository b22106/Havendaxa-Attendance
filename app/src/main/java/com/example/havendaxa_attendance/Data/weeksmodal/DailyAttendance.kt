package com.example.havendaxa_attendance.Data.weeksmodal

data class DailyAttendance(
    val Date: String,
    val CheckIn1: String,
    val CheckOut1: String,
    val CheckIn2: String,
    val CheckOut2: String,
    val TotalHours: String
)
data class WeekAttendance(
    val weekLabel: String,
    val days: List<DailyAttendance>
)
