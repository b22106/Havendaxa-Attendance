package com.example.havendaxa_attendance.Repository

import com.example.havendaxa_attendance.Model.DashboardStaticsResponse
import com.example.havendaxa_attendance.objectt.RetrofitClient


class DashBoardStaticRepository {

    suspend fun getDashbprdStatics(empid:String):List<DashboardStaticsResponse>{
        return RetrofitClient.apiService.DashboradStatics(empid)
    }
}
