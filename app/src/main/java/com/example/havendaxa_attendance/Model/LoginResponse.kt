package com.example.havendaxa_attendance.Model

data class LoginResponse(
    val empid: String,
    val name: String,
    val department:String,
    val contact:String,
    val login:String,
    val status:String,
    val error:String
    // Add other fields if the API returns more
)
