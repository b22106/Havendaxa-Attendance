package com.example.havendaxa_attendance.UiState

import com.example.havendaxa_attendance.Model.ForogotPasswordResponse

sealed class ForgotPasswordUiState {
    object Idle : ForgotPasswordUiState()
    object Loading : ForgotPasswordUiState()
    data class Success(val data: ForogotPasswordResponse) : ForgotPasswordUiState()
    data class Error(val message: String) : ForgotPasswordUiState()
}
