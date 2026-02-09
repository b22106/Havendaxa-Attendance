package com.example.havendaxa_attendance.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.havendaxa_attendance.Repository.RemarksDataRepository
import com.example.havendaxa_attendance.UiState.RemarkUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RemarkDataViewModel(private val repository: RemarksDataRepository = RemarksDataRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<RemarkUiState>(RemarkUiState.Idle)
    val uiState: StateFlow<RemarkUiState> = _uiState.asStateFlow()

    fun fetchRemarks(leadId: String) {
        viewModelScope.launch {
            _uiState.value = RemarkUiState.Loading
            try {
                val data = repository.getRemakData(leadId)
                _uiState.value = RemarkUiState.Success(data)
            } catch (e: Exception) {
                _uiState.value = RemarkUiState.Error(e.localizedMessage ?: "Unknown Error")
            }
        }
    }
}