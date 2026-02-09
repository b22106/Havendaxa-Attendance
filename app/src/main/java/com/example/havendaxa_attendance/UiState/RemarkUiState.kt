package com.example.havendaxa_attendance.UiState

import com.example.havendaxa_attendance.Model.RemarkDataResponse

sealed class RemarkUiState {
    object Loading : RemarkUiState()
    data class Success(val data: List<RemarkDataResponse>) : RemarkUiState()
    data class Error(val message: String) : RemarkUiState()
    object Idle : RemarkUiState()
}
