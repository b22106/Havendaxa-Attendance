package com.example.havendaxa_attendance.Data

import android.R

data class AttendanceResponse(
    val EmpCodeC: String,
    val EmpNameC: String,
    val ClockDateD: String,
    val DeptCodeC: String,
    val TimeClk1N: Double,
    val TimeClk2N: Double,
    val TimeClk3N: Double,
    val TimeClk4N: Double,
    val TimeClk5N: Double,
    val TimeClk6N: Double,
    val TimeClk7N: Double,
    val TimeInN: Double,
    val TimeOutN: Double,
    val NormalN: Double,
    val LatenessN: Double,
    val UnderN: Double,
    val ActlWrkHrsN: Double,
    val Total_working: String,
    val Total_break: String
)

