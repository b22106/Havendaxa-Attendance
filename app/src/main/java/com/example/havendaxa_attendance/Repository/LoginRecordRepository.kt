package com.example.havendaxa_attendance.Repository

import com.example.havendaxa_attendance.Model.LoginRecordModel
import com.example.havendaxa_attendance.objectt.RetrofitClient

class LoginRecordRepository {
    suspend fun fetchLoginRecords(empId: String): List<LoginRecordModel> {
        return RetrofitClient.apiService.loginRecord(empId)
    }
}