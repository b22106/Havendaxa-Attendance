package com.example.havendaxa_attendance.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.havendaxa_attendance.Repository.DurationRepository
import kotlinx.coroutines.launch

class DurationViewModel(private val repository: DurationRepository) : ViewModel() {

    var totalCalls by mutableStateOf(0)
    var talkTime by mutableStateOf("0")
    var ringingTime by mutableStateOf("0")
    var isLoading by mutableStateOf(false)

    fun loadTotalDuration(empId: String, empNum: String, date: String) {
        viewModelScope.launch {
            isLoading = true
            try {
                val response = repository.fetchTotalDuration(empId, empNum, date)
                totalCalls = response.Total_Calls
                talkTime = response.Talk_Time
                ringingTime = response.Ringing_Time
            } catch (e: Exception) {
                totalCalls = 0
                talkTime = "0"
                ringingTime = "0"
            } finally {
                isLoading = false
            }
        }
    }
}
