package com.example.havendaxa_attendance.ViewModel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.havendaxa_attendance.Model.InquiryResponse
import com.example.havendaxa_attendance.Repository.AddInquiryRepository
import com.example.havendaxa_attendance.Repository.InquiryRepository
import kotlinx.coroutines.launch


class AddEnquiryViewModel : ViewModel() {

    private val repository = AddInquiryRepository()

    var inquiryResponse by mutableStateOf<InquiryResponse?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun sendInquiry(
        empId: String?,
        fullname: String?,
        email: String?,
        callStatus: String?,
        followUpDate: String?,
        followUpTime: String?,
        leadSource: String?,
        project: String?,
        address: String?,
        city: String?,
        state: String?,
        pincode: String?,
        profession: String?,
        mobile: String?,
        budget: String?,
        meetAgenda: String?,
        meetDate: String?,
        meetTime: String?,
        meetingStatus: String?,
        meetAddress: String?,
        meetCity: String?,
        meetState: String?,
        meetLink: String?,
        remark: String?
    ) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                Log.d("kunal>>>>", "sendInquiry: $empId")
                inquiryResponse = repository.addInquiry(
                    empId, fullname, email, callStatus,
                    followUpDate, followUpTime, leadSource, project,
                    address, city, state, pincode, profession,
                    mobile, budget, meetAgenda, meetDate,
                    meetTime, meetingStatus, meetAddress, meetCity,
                    meetState, meetLink, remark
                )
            } catch (e: Exception) {
                errorMessage = e.message
            } finally {
                isLoading = false
            }
        }
    }
}
