package com.example.havendaxa_attendance.Repository

import com.example.havendaxa_attendance.Data.RecordingResponse
import com.example.havendaxa_attendance.objectt.RetrofitClient

class RecordingRepository {
    private val api = RetrofitClient.apiService

    suspend fun fetchRecordings(leadId: String): List<RecordingResponse> {
        return api.getRecordings(leadId)
    }
}
