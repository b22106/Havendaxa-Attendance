package com.example.havendaxa_attendance.ViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.havendaxa_attendance.Model.FlterResponse
import com.example.havendaxa_attendance.Repository.EnquiryRepo
import kotlinx.coroutines.launch

class EquiryViewModel(private val repository: EnquiryRepo) : ViewModel() {

    var enquiryList by mutableStateOf<List<FlterResponse>>(emptyList())
    var isLoading by mutableStateOf(false)
    var errorMessage by mutableStateOf("")

    fun getFollowUps(empId: String, callStatus: String) {
        viewModelScope.launch {
            isLoading = true
            try {
                val response = repository.fetchFollowUps(empId, callStatus)
                enquiryList = response
                errorMessage = ""
            } catch (e: Exception) {
                errorMessage = e.message ?: "Unknown error occurred"
            } finally {
                isLoading = false
            }
        }
    }
}
