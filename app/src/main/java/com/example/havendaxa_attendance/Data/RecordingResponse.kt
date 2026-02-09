package com.example.havendaxa_attendance.Data

import kotlinx.serialization.Serializable

@Serializable
data class RecordingResponse(
    val id: String,
    val leadid: String,
    val callId: String,
    val entrydate: String,
    val entrytime: String,
    val caller_number: String,
    val destination_number: String,
    val answerSTime: String,
    val answerDuration: String,
    val talkDuration: String,
    val totalRingDuration: String,
    val recording: String,
    val call_type: String,
    val caller_name: String,
    val destination_name: String,
    val empid: String
)
