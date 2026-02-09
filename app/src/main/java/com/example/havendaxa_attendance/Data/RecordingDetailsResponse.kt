package com.example.havendaxa_attendance.Data

import androidx.compose.ui.text.AnnotatedString

data class RecordingDetailsResponse(
    val audioUrl: String,
    val text: String,
    val sentiment: Sentiment,

)

data class Sentiment(
    val type: String,
    val message: String,
    val confidence: Int
)