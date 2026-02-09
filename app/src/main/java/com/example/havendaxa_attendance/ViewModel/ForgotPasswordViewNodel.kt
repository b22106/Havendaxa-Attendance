package com.example.havendaxa_attendance.ViewModel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.havendaxa_attendance.Repository.ForgotPasswordRepository
import com.example.havendaxa_attendance.UiState.ForgotPasswordUiState
import kotlinx.coroutines.launch

class ForgotPasswordViewNodel  :ViewModel() {
    private val repository = ForgotPasswordRepository()

    private val _responseState = mutableStateOf<ForgotPasswordUiState>(ForgotPasswordUiState.Idle)
    val responseState: State<ForgotPasswordUiState> = _responseState

    fun forgotPassword(empId: String) {
        _responseState.value = ForgotPasswordUiState.Loading

        viewModelScope.launch {
            try {
                val response = repository.forgot(empId)
                _responseState.value = ForgotPasswordUiState.Success(response)
            } catch (e: Exception) {
                _responseState.value = ForgotPasswordUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

}