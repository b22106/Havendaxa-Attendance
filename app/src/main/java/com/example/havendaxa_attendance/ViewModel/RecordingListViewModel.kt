package com.example.havendaxa_attendance.ViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.havendaxa_attendance.Data.RecordingResponse
import com.example.havendaxa_attendance.Repository.RecordingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RecordingListViewModel : ViewModel() {
    private val repo = RecordingRepository()
    private val _recordings = MutableStateFlow<List<RecordingResponse>>(emptyList())
    val recordings: StateFlow<List<RecordingResponse>> = _recordings
    fun getRecordings(leadId: String) {
        viewModelScope.launch {
            try {
                val response = repo.fetchRecordings(
                    leadId
                )
                _recordings.value = response
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
