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

class TransactionViewModel:ViewModel() {

    private val empId = "HDVS01" // Your employee ID

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _message = MutableStateFlow<String?>(null)
    val message = _message.asStateFlow()

    private val _addtransactionSuccess = MutableStateFlow(false)
    val addTransactionSuccess = _addtransactionSuccess.asStateFlow()

    fun addTransaction(
        context: Context,
        amount: String,
        paymentto: String,
        paymentMode: String,
        paymentAttachmentUri: Uri?

    ) = viewModelScope.launch {
        _isLoading.value = true
        _addtransactionSuccess.value = false // Reset success state
        _message.value = null // Clear previous messages

        try {
            val empIdPart = empId.toRequestBody("text/plain".toMediaTypeOrNull())
            val amountPart = amount.toRequestBody("text/plain".toMediaTypeOrNull())
            val paymenttoPart = paymentto.toRequestBody("text/plain".toMediaTypeOrNull())
            val paymentModePart = paymentMode.toRequestBody("text/plain".toMediaTypeOrNull())

//            // Convert Uri to MultipartBody.Part for description attachment
//            val descAttachmentPart = descriptionAttachmentUri?.let { uri ->
//                uriToFile(context, uri)?.let { file ->
//                    val requestBody = file.asRequestBody("image/*".toMediaTypeOrNull())
//                    MultipartBody.Part.createFormData(
//                        "description_attachment",
//                        file.name,
//                        requestBody
//                    )
//                }
//            }

            // Convert Uri to MultipartBody.Part for payment attachment
            val payAttachmentPart = paymentAttachmentUri?.let { uri ->
                uriToFile(context, uri)?.let { file ->
                    val requestBody = file.asRequestBody("image/*".toMediaTypeOrNull())
                    MultipartBody.Part.createFormData("payment_attachment", file.name, requestBody)
                }
            }

            Log.d("TransactionViewModel", "Sending Expense Data:")
            Log.d("TransactionViewModel", "  Emp ID: $empId")
            Log.d("TransactionViewModel", "  Amount: $amount")
            Log.d("TransactionViewModel", "  paymentTo: $paymentto")
            Log.d("TransactionViewModel", "  Payment Mode: $paymentMode")
//            Log.d(
//                "TransactionViewModel",
//                "  Description Attachment URI: $descriptionAttachmentUri (Part: ${descAttachmentPart?.body})"
//            )
            Log.d(
                "TransactionViewModel",
                "  Payment Attachment URI: $paymentAttachmentUri (Part: ${payAttachmentPart?.body})"
            )


            val response = RetrofitClientApi.api.addTransfer(
                empId = empIdPart.toString(),
                amount= amountPart.toString(),
                paymentTo= paymenttoPart.toString(),
                paymentMode=paymentModePart.toString()



            )

            if (response.isSuccessful) {
                val successMessage = response.body()?.message ?: "Transaction added successfully!"
                Log.d("TransactionViewModel", "API Success: $successMessage")
                _message.value = successMessage
                _addtransactionSuccess.value = true // Indicate success
            } else {
                val errorBody = response.errorBody()?.string()
                val errorMessage = response.body()?.message
                    ?: "Failed to add expense: ${response.code()} ${response.message()}"
                Log.e("TransactionViewModel", "API Error: $errorMessage | Body: $errorBody")
                _message.value = errorMessage
                _addtransactionSuccess.value = false
            }
        } catch (e: Exception) {
            Log.e("TransactionViewModel", "Error adding expense: ${e.localizedMessage}", e)
            _message.value = "Error: ${e.localizedMessage}"
            _addtransactionSuccess.value = false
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
            Log.e("TransactionViewModel", "Error converting URI to file: ${e.localizedMessage}", e)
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
        _addtransactionSuccess.value = false
    }
}
