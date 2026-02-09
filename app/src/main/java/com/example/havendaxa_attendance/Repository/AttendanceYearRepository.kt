package com.example.havendaxa_attendance.Repository

import com.example.havendaxa_attendance.Model.AttendanceYear
import com.example.havendaxa_attendance.Model.LoginRecordModel
import com.example.havendaxa_attendance.objectt.RetrofitClient

class AttendanceYearRepository {
    suspend fun fetchAttendanceYearRecords(empId: String): List<AttendanceYear> {
        return RetrofitClient.apiService.AttendanceYear(empId)
    }
}