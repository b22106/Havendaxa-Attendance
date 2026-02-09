package com.example.havendaxa_attendance.Repository

import com.example.havendaxa_attendance.Model.LoginResponse
import com.example.havendaxa_attendance.objectt.RetrofitClient

class LoginRepo {
    suspend fun login(empId: String, password: String): LoginResponse {
        return RetrofitClient.apiService.login(empId, password)
    }
}