package com.example.havendaxa_attendance.Repository

import com.example.havendaxa_attendance.Model.ForogotPasswordResponse
import com.example.havendaxa_attendance.objectt.RetrofitClient

class ForgotPasswordRepository {
   suspend fun forgot(empid:String):ForogotPasswordResponse{
        return RetrofitClient.apiService.ForgotPassword(empid)
    }
}