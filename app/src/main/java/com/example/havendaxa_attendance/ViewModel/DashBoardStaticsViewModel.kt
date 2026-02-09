package com.example.havendaxa_attendance.ViewModel

import androidx.lifecycle.ViewModel


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.example.havendaxa_attendance.Model.DashboardStaticsResponse
import com.example.havendaxa_attendance.Repository.DashBoardStaticRepository
import kotlinx.coroutines.launch

class DashBoardStaticsViewModel : ViewModel() {

    private val repository = DashBoardStaticRepository()
    var dashboardStatics by mutableStateOf<List<DashboardStaticsResponse>>(emptyList())
        private set
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set
    fun getDashboardStatics(empId: String) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                dashboardStatics = repository.getDashbprdStatics(empId)
            } catch (e: Exception) {
                errorMessage = e.message ?: "Something went wrong"
            } finally {
                isLoading = false
            }
        }
    }
}

