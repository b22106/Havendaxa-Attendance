package com.example.havendaxa_attendance.ViewModel

import android.content.res.Resources
import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.havendaxa_attendance.Model.InquiryEditRequest
import com.example.havendaxa_attendance.Model.InquiryEditResponse
import com.example.havendaxa_attendance.Repository.InquiryRepository
import kotlinx.coroutines.launch


class EditInquiryViewModel(private val repository: InquiryRepository) : ViewModel() {
    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    private val _response = mutableStateOf<InquiryEditResponse?>(null)
    val response: State<InquiryEditResponse?> = _response

    private val _errorMessage = mutableStateOf<String?>(null)
    val errorMessage: State<String?> = _errorMessage

    fun editInquiry(request: InquiryEditRequest) {
        Log.d("cc>>>>>", "editInquiry: $request")
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                val params = request.toMap()
                val result = repository.editInquiry(params)
                _response.value = result
            } catch (e: Exception) {
                _errorMessage.value = e.localizedMessage ?: "Unknown error"
            } finally {
                _isLoading.value = false
            }
        }
    }
    fun InquiryEditRequest.toMap(): Map<String, String> = mapOf(
        "tableid" to tableid,
        "empid" to empid,
        "fullname" to fullname,
        "email" to email,
        "callstatus" to callstatus,
        "followupdate" to followupdate,
        "followuptime" to followuptime,
        "leadsource" to leadsource,
        "project" to project,
        "address" to address,
        "city" to city,
        "state" to state,
        "pincode" to pincode,
        "profession" to profession,
        "mobile" to mobile,
        "budget" to budget,
        "meetagenda" to meetagenda,
        "meetdate" to meetdate,
        "meettime" to meettime,
        "meetingstatus" to meetingstatus,
        "meetaddress" to meetaddress,
        "meetcity" to meetcity,
        "meetstate" to meetstate,
        "meetlink" to meetlink,
        "remark" to remark
    )
}