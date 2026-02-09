package com.example.havendaxa_attendance.Repository

import com.example.havendaxa_attendance.Model.AddReamrksResponse
import com.example.havendaxa_attendance.objectt.RetrofitClient

class AddRemarksRepository() {
    suspend fun addRemarks(leadid:String,remarks:String):AddReamrksResponse
    {
        return RetrofitClient.apiService.AddRemarks(leadid,remarks)
    }
}