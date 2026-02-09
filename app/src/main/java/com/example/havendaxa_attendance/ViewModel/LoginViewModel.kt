package com.example.havendaxa_attendance.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.havendaxa_attendance.Model.LoginResponse
import com.example.havendaxa_attendance.Repository.LoginRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoginViewModel(private val repository: LoginRepo = LoginRepo()) : ViewModel() {

    private val _loginState = MutableStateFlow<LoginResponse?>(null)
    val loginState: StateFlow<LoginResponse?> = _loginState
    val loginTrigger = MutableStateFlow(0)

    fun login(empId: String, password: String) {
        viewModelScope.launch {
            try {
                val response = repository.login(empId, password)
                _loginState.value = response
                loginTrigger.value++
            } catch (e: Exception) {
                // Handle error by creating a dummy error response
                _loginState.value = LoginResponse(
                    empid = empId,
                    name = "",
                    department = "",
                    contact = "",
                    login = "0",
                    status = "error",
                    error = e.message ?: "Unknown error"
                )
            }
        }
    }
}
