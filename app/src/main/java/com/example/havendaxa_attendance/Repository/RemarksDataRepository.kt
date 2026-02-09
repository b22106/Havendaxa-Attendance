package com.example.havendaxa_attendance.Repository

import com.example.havendaxa_attendance.Model.RemarkDataResponse
import com.example.havendaxa_attendance.objectt.RetrofitClient

class RemarksDataRepository {
    suspend fun getRemakData(leadid:String):List<RemarkDataResponse>{
        return RetrofitClient.apiService.RemarksData(leadid)
    }
}