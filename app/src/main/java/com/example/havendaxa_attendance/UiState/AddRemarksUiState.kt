package com.example.havendaxa_attendance.UiState

import com.example.havendaxa_attendance.Model.AddReamrksResponse

sealed class AddRemarksUiState {
    object Idle : AddRemarksUiState()
    object Loading : AddRemarksUiState()
    data class Success(val response: AddReamrksResponse) : AddRemarksUiState()
    data class Error(val message: String) : AddRemarksUiState()
}
