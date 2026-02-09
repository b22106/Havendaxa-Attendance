package com.example.havendaxa_attendance.Repository

import androidx.compose.animation.core.rememberInfiniteTransition
import com.example.havendaxa_attendance.Model.AttendanceMonth
import com.example.havendaxa_attendance.objectt.RetrofitClient

class AttendanceMonthRepository {
    suspend fun fetchAttendanceMonth(empid:String, year:String):List<AttendanceMonth>{
        return RetrofitClient.apiService.AttendanceMonth(empid,year)
    }
}