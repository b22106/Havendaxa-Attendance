package com.example.havendaxa_attendance.ViewModel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.havendaxa_attendance.Data.AttendanceSummaryResponse
import com.example.havendaxa_attendance.objectt.RetrofitClientApi
import kotlinx.coroutines.launch


class AttendanceSummaryViewModel : ViewModel() {
    var present by mutableStateOf("00")
    var absent by mutableStateOf("00")
    var leave by mutableStateOf("00")
    var lateIn by mutableStateOf("00")

    fun fetchSummary(empId: String, month: String, year: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClientApi.api.getAttendanceSummary(empId, month, year)
                response.forEach {
                    when (it.name) {
                        "Present" -> present = it.num.toString()
                        "Absent" -> absent = it.num.toString()
                        "Leave" -> leave = it.num.toString()
                        "Late In" -> lateIn = it.num.toString()
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}

