package com.example.havendaxa_attendance.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.havendaxa_attendance.Interface.TaskApiService
import com.example.havendaxa_attendance.objectt.RetrofitClientApi

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class AttendanceStatic_ViewModel : ViewModel() {
    private val _stats = MutableStateFlow<List<TaskApiService.AttendanceStat>>(emptyList())
    val stats: StateFlow<List<TaskApiService.AttendanceStat>> = _stats

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    fun fetchStats(empCode: String, month: String, year: String) {
        viewModelScope.launch {
            try {
                _loading.value = true
                val response = RetrofitClientApi.api.getAttendanceStats(empCode, month, year)
                _stats.value = response
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _loading.value = false
            }
        }
    }
}
