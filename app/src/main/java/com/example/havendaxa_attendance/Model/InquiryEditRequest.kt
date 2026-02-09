package com.example.havendaxa_attendance.Model

data class InquiryEditRequest(
    val tableid: String,
    val empid: String,
    val fullname: String,
    val email: String,
    val callstatus: String,
    val followupdate: String,
    val followuptime: String,
    val leadsource: String,
    val project: String,
    val address: String,
    val city: String,
    val state: String,
    val pincode: String,
    val profession: String,
    val mobile: String,
    val budget: String,
    val meetagenda: String,
    val meetdate: String,
    val meettime: String,
    val meetingstatus: String,
    val meetaddress: String,
    val meetcity: String,
    val meetstate: String,
    val meetlink: String,
    val remark: String
)
data class InquiryEditResponse(

    val callaction:String,
    val status:String
)
