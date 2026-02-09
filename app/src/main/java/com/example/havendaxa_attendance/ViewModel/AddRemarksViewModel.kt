package com.example.havendaxa_attendance.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.havendaxa_attendance.Repository.AddRemarksRepository
import com.example.havendaxa_attendance.UiState.AddRemarksUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AddRemarksViewModel:ViewModel()
{
    private val repository=AddRemarksRepository()
    private val _remarksState = MutableStateFlow<AddRemarksUiState>(AddRemarksUiState.Idle)
    val remarksState: StateFlow<AddRemarksUiState> = _remarksState

    fun addRemarks(leadId: String, remarks: String) {
        _remarksState.value = AddRemarksUiState.Loading
        viewModelScope.launch {
            try {
                val response = repository.addRemarks(leadId, remarks)
                _remarksState.value = AddRemarksUiState.Success(response)
            } catch (e: Exception) {
                _remarksState.value = AddRemarksUiState.Error(e.message ?: "Unknown Error")
            }
        }
    }
}