package com.example.havendaxa_attendance.Data

data class CheckResponse(
    val status: Boolean,
    val message: String
)
data class CallDetailsResponse(
    val status: Boolean,
    val callernumber: String,
    val destinationnumber: String,
    val answerSTime: String
)