package com.example.havendaxa_attendance.ViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.havendaxa_attendance.Model.LoginRecordModel
import com.example.havendaxa_attendance.Repository.LoginRecordRepository
import kotlinx.coroutines.launch

class LoginRecordViewModel: ViewModel() {

    private val repository = LoginRecordRepository()

    var loginRecords by mutableStateOf<List<LoginRecordModel>>(emptyList())
    private set

    var isLoading by mutableStateOf(false)
    private set

    var errorMessage by mutableStateOf<String?>(null)
    private set

    fun getLoginRecords(empId: String) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                loginRecords = repository.fetchLoginRecords(empId)
            } catch (e: Exception) {
                errorMessage = e.message
            } finally {
                isLoading = false
            }
        }
    }}
