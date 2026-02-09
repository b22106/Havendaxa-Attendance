package com.example.havendaxa_attendance.ViewModel

// ViewModel/AdvanceViewModel.kt

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.example.havendaxa_attendance.Model.AdvanceTransaction
import com.example.havendaxa_attendance.Model.toAdvanceTransaction
import com.example.havendaxa_attendance.objectt.RetrofitClientApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AdvanceViewModel : ViewModel() {
    private val empId = "HDVS01"

    private val _advanceTransactions = MutableStateFlow<List<AdvanceTransaction>>(emptyList())
    val advanceTransactions = _advanceTransactions.asStateFlow()

    private val _totalAdvanceAmount = MutableStateFlow("₹0.00") // For the total display
    val totalAdvanceAmount = _totalAdvanceAmount.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _message = MutableStateFlow<String?>(null) // For error/success messages
    val message = _message.asStateFlow()

    init {
        fetchAdvanceTransactions()
    }

    fun fetchAdvanceTransactions() = viewModelScope.launch {
        _isLoading.value = true
        _message.value = null // Clear previous messages
        try {
            val response = RetrofitClientApi.api.getAdvanceTransactions(empId)
            if (response.isSuccessful) {
                val apiAdvanceResponses = response.body().orEmpty()
                Log.d("AdvanceViewModel", "Fetched ${apiAdvanceResponses.size} advance transactions.")

                val transactions = apiAdvanceResponses.map { it.toAdvanceTransaction() }
                _advanceTransactions.value = transactions
                Log.d("AdvanceViewModel", "Converted Advance Transactions: $transactions")

                // Calculate total amount
                val total = transactions.sumOf {
                    it.amount?.replace("₹", "")?.toDoubleOrNull() ?: 0.0
                }
                _totalAdvanceAmount.value = "₹%.2f".format(total) // Format to 2 decimal places

            } else {
                val errorBody = response.errorBody()?.string()
                val errorMessage = "Failed to load advances: ${response.code()} ${response.message()}"
                Log.e("AdvanceViewModel", "$errorMessage | Error Body: $errorBody")
                _message.value = errorMessage
            }
        } catch (e: Exception) {
            Log.e("AdvanceViewModel", "Error fetching advance transactions: ${e.localizedMessage}", e)
            _message.value = "Error: ${e.localizedMessage}"
        } finally {
            _isLoading.value = false
        }
    }

    fun clearMessage() {
        _message.value = null
    }
}