package com.example.havendaxa_attendance.Repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.havendaxa_attendance.Data.SheduleCallRes
import com.example.havendaxa_attendance.Interface.ApiService

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Callback

class ScheduleCallRepository(val apiService: ApiService) {

    suspend fun scheduleCall(
        investorId: String,
        name: String,
        email: String,
        phone: String,
        slot: String,
        callDate: String,
        callTime: String
    ): SheduleCallRes? {
        return try {
            withContext(Dispatchers.IO) {
                apiService.sheduleCall(investorId, name, email, phone, slot, callDate, callTime)
            }
        } catch (e: Exception) {
            null
        }
    }
}