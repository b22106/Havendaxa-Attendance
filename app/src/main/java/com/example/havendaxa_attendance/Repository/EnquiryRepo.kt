package com.example.havendaxa_attendance.Repository

import com.example.havendaxa_attendance.Model.FlterResponse
import com.example.havendaxa_attendance.Model.LoginResponse
import com.example.havendaxa_attendance.objectt.RetrofitClient
import retrofit2.Call
import retrofit2.Response

class EnquiryRepo {
    suspend fun fetchFollowUps(empId: String, callStatus: String): List<FlterResponse> {
        return RetrofitClient.apiService.inquiry(empId,callStatus)
    }
}