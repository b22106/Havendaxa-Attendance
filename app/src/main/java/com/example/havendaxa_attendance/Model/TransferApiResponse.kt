package com.example.havendaxa_attendance.Model

import com.google.gson.annotations.SerializedName

data class TransferApiResponse(
    @SerializedName("status") val status: String,
    @SerializedName("message") val message: String
)
