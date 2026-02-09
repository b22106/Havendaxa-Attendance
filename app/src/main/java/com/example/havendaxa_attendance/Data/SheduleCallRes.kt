package com.example.havendaxa_attendance.Data

data class SheduleCallRes(
    val call:String,
    val entry:String,
    val sessionid:String
)
data class PaymentResponse(
    val property_amount:String,
    val token:String,
    val token_amount:String,
    val partial_amount:String,
    val total_paid:Int
)
data class InsertPaymentResponse(
    val status:String,
    val amount:String,
    val razorpayid:String,
    val investorid:String
)
