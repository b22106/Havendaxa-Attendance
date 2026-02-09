package com.example.havendaxa_attendance.Data

data class TotalTimeResponse(
    val user_id: String,
    val date: String,
    val total_time_minutes: Int,
    val check_ins: List<String> = emptyList(),    // ISO date strings or time strings
    val check_outs: List<String> = emptyList()
)