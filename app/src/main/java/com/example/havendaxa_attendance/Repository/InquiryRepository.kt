package com.example.havendaxa_attendance.Repository

import com.example.havendaxa_attendance.Interface.ApiService
import com.example.havendaxa_attendance.Model.InquiryEditResponse

class InquiryRepository(private val apiService: ApiService) {
    suspend fun editInquiry(params: Map<String, String>): InquiryEditResponse {
        return apiService.editInquiry(params)
    }
}