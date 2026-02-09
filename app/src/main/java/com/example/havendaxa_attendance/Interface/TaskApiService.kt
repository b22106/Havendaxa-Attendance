package com.example.havendaxa_attendance.Interface

import com.example.havendaxa_attendance.Data.AttendanceSummaryResponse
import com.example.havendaxa_attendance.Data.Meeting
import com.example.havendaxa_attendance.Data.Task
import com.example.havendaxa_attendance.Model.AdvanceResponse
import com.example.havendaxa_attendance.Model.TransferApiResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Query

interface TaskApiService {
    @GET("daily-task.php")
    suspend fun insertTask(
        @Query("title") title: String,
        @Query("description") description: String,
        @Query("status") status: String,
        @Query("assigntoid") assigntoid: String,
        @Query("assigntoname") assigntoname: String,
        @Query("startdate") startdate: String,
        @Query("starttime") starttime: String
    ): String

    @GET("dailytask-update.php")
    suspend fun updateTask(
        @Query("taskid") taskid: Int,
        @Query("title") title: String,
        @Query("description") description: String,
        @Query("status") status: String,
        @Query("assigntoid") assigntoid: String,
        @Query("assigntoname") assigntoname: String,
        @Query("startdate") startdate: String,
        @Query("starttime") starttime: String
    ): String

    @GET("dailytask-all.php")
    suspend fun getAllTasks(
        @Query("empid") empid: String
    ): List<Task>

    // Generic response for operations that just return a message
    data class ApiResponseMessage(
        val message: String
    )

    @Multipart
    @POST("add-expense.php")
    suspend fun addExpense(
        @Part("empid") empId: RequestBody,
        @Part("amount") amount: RequestBody,
        @Part("description") description: RequestBody,
        @Part("payment_mode") paymentMode: RequestBody,
        @Part description_attachment: MultipartBody.Part?, // Optional file for description
        @Part payment_attachment: MultipartBody.Part?     // Optional file for payment
    ): Response<ApiResponseMessage>

    // Generic response for operations that just return a message
    @GET("view-advance.php")
    suspend fun getAdvanceTransactions(
        @Query("empid") empId: String
    ): Response<List<AdvanceResponse>>
    @GET("add-transfer.php")
    suspend fun addTransfer(
        @Query("empid") empId: String,
        @Query("amount") amount: String,
        @Query("paymentto") paymentTo: String,
        @Query("paymentmode") paymentMode: String
    ): Response<TransferApiResponse>
    @GET("schedulemeeting-all.php")
    suspend fun getAllMeetings(@Query("empid") empId: String): Response<List<Meeting>>
    @GET("schedulemeeting.php")
    suspend fun scheduleNewMeeting(
        @Query("empid") empId: String,
        @Query("meeting_date") date: String, // "YYYY-MM-DD"
        @Query("meeting_time") time: String, // "HH:mm"
        @Query("clientname") clientName: String,
        @Query("phone") phone: String,
        @Query("description") description: String,
        @Query("meeting_link") meetingLink: String,
        @Query("address") address: String,
        @Query("meeting_type") meetingType: String, // "online" or "offline"
        @Query("status") status: String = "scheduled"
    ): Response<Unit>

    @GET("schedulemeeting-update.php") // Using GET as per URL structure
    suspend fun updateMeeting(
        @Query("meetingid") meetingId: String,
        @Query("empid") empId: String,
        @Query("meeting_date") date: String, // "YYYY-MM-DD"
        @Query("meeting_time") time: String, // "HH:mm"
        @Query("clientname") clientName: String,
        @Query("phone") phone: String,
        @Query("description") description: String,
        @Query("meeting_link") meetingLink: String,
        @Query("address") address: String,
        @Query("meeting_type") meetingType: String, // "online" or "offline"
        @Query("status") status: String
    ): Response<Unit>

    @GET("daily-attendance.php")
    suspend fun getDailyAttendance(
        @Query("empid") empId: String,
        @Query("choosedate") date: String
    ): ResponseBody

    @GET("attendance-statics.php")
    suspend fun getAttendanceSummary(
        @Query("EmpCodeC") empCode: String,
        @Query("Month") month: String,
        @Query("Year") year: String
    ): List<AttendanceSummaryResponse>

    @GET("attendance-statics.php")
    suspend fun getAttendanceStats(
        @Query("EmpCodeC") empCode: String,
        @Query("Month") month: String,
        @Query("Year") year: String
    ): List<AttendanceStat>

    data class AttendanceStat(
        val name: String,
        val num: Int
    )

}





