package com.example.havendaxa_attendance.ViewModel



import android.content.Context
import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.havendaxa_attendance.objectt.RetrofitClientApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import java.io.FileOutputStream

class ExpenseViewModel : ViewModel() {

    private val empId = "HDVS01" // Your employee ID

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _message = MutableStateFlow<String?>(null)
    val message = _message.asStateFlow()

    private val _addExpenseSuccess = MutableStateFlow(false)
    val addExpenseSuccess = _addExpenseSuccess.asStateFlow()

    fun addExpense(
        context: Context,
        amount: String,
        description: String,
        paymentMode: String,
        descriptionAttachmentUri: Uri?,
        paymentAttachmentUri: Uri?
    ) = viewModelScope.launch {
        _isLoading.value = true
        _addExpenseSuccess.value = false // Reset success state
        _message.value = null // Clear previous messages

        try {
            val empIdPart = empId.toRequestBody("text/plain".toMediaTypeOrNull())
            val amountPart = amount.toRequestBody("text/plain".toMediaTypeOrNull())
            val descriptionPart = description.toRequestBody("text/plain".toMediaTypeOrNull())
            val paymentModePart = paymentMode.toRequestBody("text/plain".toMediaTypeOrNull())

            // Convert Uri to MultipartBody.Part for description attachment
            val descAttachmentPart = descriptionAttachmentUri?.let { uri ->
                uriToFile(context, uri)?.let { file ->
                    val requestBody = file.asRequestBody("image/*".toMediaTypeOrNull())
                    MultipartBody.Part.createFormData("description_attachment", file.name, requestBody)
                }
            }

            // Convert Uri to MultipartBody.Part for payment attachment
            val payAttachmentPart = paymentAttachmentUri?.let { uri ->
                uriToFile(context, uri)?.let { file ->
                    val requestBody = file.asRequestBody("image/*".toMediaTypeOrNull())
                    MultipartBody.Part.createFormData("payment_attachment", file.name, requestBody)
                }
            }

            Log.d("ExpenseViewModel", "Sending Expense Data:")
            Log.d("ExpenseViewModel", "  Emp ID: $empId")
            Log.d("ExpenseViewModel", "  Amount: $amount")
            Log.d("ExpenseViewModel", "  Description: $description")
            Log.d("ExpenseViewModel", "  Payment Mode: $paymentMode")
            Log.d("ExpenseViewModel", "  Description Attachment URI: $descriptionAttachmentUri (Part: ${descAttachmentPart?.body})")
            Log.d("ExpenseViewModel", "  Payment Attachment URI: $paymentAttachmentUri (Part: ${payAttachmentPart?.body})")


            val response = RetrofitClientApi.api.addExpense(
                empId = empIdPart,
                amount = amountPart,
                description = descriptionPart,
                paymentMode = paymentModePart,
                description_attachment = descAttachmentPart,
                payment_attachment = payAttachmentPart
            )

            if (response.isSuccessful) {
                val successMessage = response.body()?.message ?: "Expense added successfully!"
                Log.d("ExpenseViewModel", "API Success: $successMessage")
                _message.value = successMessage
                _addExpenseSuccess.value = true // Indicate success
            } else {
                val errorBody = response.errorBody()?.string()
                val errorMessage = response.body()?.message ?: "Failed to add expense: ${response.code()} ${response.message()}"
                Log.e("ExpenseViewModel", "API Error: $errorMessage | Body: $errorBody")
                _message.value = errorMessage
                _addExpenseSuccess.value = false
            }
        } catch (e: Exception) {
            Log.e("ExpenseViewModel", "Error adding expense: ${e.localizedMessage}", e)
            _message.value = "Error: ${e.localizedMessage}"
            _addExpenseSuccess.value = false
        } finally {
            _isLoading.value = false
        }
    }

    // Helper function to convert Uri to File for MultipartBody
    private fun uriToFile(context: Context, uri: Uri): File? {
        val contentResolver = context.contentResolver
        val fileName = getFileName(context, uri) ?: "temp_file"
        val file = File(context.cacheDir, fileName)
        try {
            contentResolver.openInputStream(uri)?.use { inputStream ->
                FileOutputStream(file).use { outputStream ->
                    inputStream.copyTo(outputStream)
                }
            }
            return file
        } catch (e: Exception) {
            Log.e("ExpenseViewModel", "Error converting URI to file: ${e.localizedMessage}", e)
            return null
        }
    }

    // Helper function to get file name from Uri
    private fun getFileName(context: Context, uri: Uri): String? {
        var result: String? = null
        if (uri.scheme == "content") {
            val cursor = context.contentResolver.query(uri, null, null, null, null)
            cursor?.use {
                if (it.moveToFirst()) {
                    val nameIndex = it.getColumnIndex("_display_name")
                    if (nameIndex != -1) {
                        result = it.getString(nameIndex)
                    }
                }
            }
        }
        if (result == null) {
            result = uri.path
            val cut = result?.lastIndexOf('/')
            if (cut != -1) {
                if (cut != null) {
                    result = result?.substring(cut + 1)
                }
            }
        }
        return result
    }

    fun clearMessage() {
        _message.value = null
    }

    fun resetAddExpenseSuccess() {
        _addExpenseSuccess.value = false
    }
}