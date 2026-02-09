package com.example.havendaxa_attendance.ViewModel



import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.havendaxa_attendance.Data.CallDetailsResponse
import com.example.havendaxa_attendance.objectt.ApiClient
import kotlinx.coroutines.launch

class CallViewModel : ViewModel() {


    var loading by mutableStateOf(true)
        private set

    var matched by mutableStateOf(false)
        private set

    var callDetails by mutableStateOf<CallDetailsResponse?>(null)
        private set

    fun fetchAndCheck(
        callerNumber: String,
        destinationNumber: String,
        answerSTime: String
    ) {
        viewModelScope.launch {
            loading = true
            try {
                // 1️⃣ Get call details
                val details = ApiClient.getApi().getCallDetails(
                    callerNumber,
                    destinationNumber,
                    answerSTime
                )
                callDetails = details

                // 2️⃣ Check number
                val check = ApiClient.getApi().checkNumber(details.callernumber)

                matched = check.status
            } catch (e: Exception) {
                matched = false
            } finally {
                loading = false
            }
        }
    }
}

