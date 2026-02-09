package com.example.havendaxa_attendance.Repository

import com.example.havendaxa_attendance.Model.InquiryResponse
import com.example.havendaxa_attendance.objectt.RetrofitClient

class AddInquiryRepository {
    suspend fun addInquiry(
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
    ): InquiryResponse {
        return RetrofitClient.apiService.addInquiry(
            empId,
            fullname,
            email,
            callStatus,
            followUpDate,
            followUpTime,
            leadSource,
            project,
            address,
            city,
            state,
            pincode,
            profession,
            mobile,
            budget,
            meetAgenda,
            meetDate,
            meetTime,
            meetingStatus,
            meetAddress,
            meetCity,
            meetState,
            meetLink,
            remark
        )
    }
}