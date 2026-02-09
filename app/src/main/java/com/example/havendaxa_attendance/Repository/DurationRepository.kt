package com.example.havendaxa_attendance.Repository

import com.example.havendaxa_attendance.Interface.ApiService


class DurationRepository(private val apiService: ApiService) {
    suspend fun fetchTotalDuration(empId: String, empNum: String, date: String) =
        apiService.getTotalDuration(empId, empNum, date)
}

