package com.example.havendaxa_attendance.Data

data class Task(
    val taskid: Int,
    val title: String,
    val description: String,
    val status: String,
    val assigntoid: String,
    val assigntoname: String,
    val startdate: String,
    val starttime: String
)
