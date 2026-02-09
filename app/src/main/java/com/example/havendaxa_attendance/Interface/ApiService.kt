package com.example.havendaxa_attendance.Interface

import com.example.havendaxa_attendance.Data.CallDetailsResponse
import com.example.havendaxa_attendance.Data.CheckInOutRequest
import com.example.havendaxa_attendance.Data.CheckResponse
import com.example.havendaxa_attendance.Data.RecordingResponse
import com.example.havendaxa_attendance.Data.SheduleCallRes
import com.example.havendaxa_attendance.Data.TotalDurationResponse
import com.example.havendaxa_attendance.Data.TotalTimeResponse
import com.example.havendaxa_attendance.Model.AddReamrksResponse
import com.example.havendaxa_attendance.Model.AttendanceMonth
import com.example.havendaxa_attendance.Model.AttendanceYear
import com.example.havendaxa_attendance.Model.DashboardStaticsResponse
import com.example.havendaxa_attendance.Model.FlterResponse
import com.example.havendaxa_attendance.Model.ForogotPasswordResponse
import com.example.havendaxa_attendance.Model.InquiryEditResponse
import com.example.havendaxa_attendance.Model.InquiryResponse
import com.example.havendaxa_attendance.Model.LoginRecordModel
import com.example.havendaxa_attendance.Model.LoginResponse
import com.example.havendaxa_attendance.Model.RemarkDataResponse
import com.example.havendaxa_attendance.ui.Screen.Remark
import com.google.gson.annotations.SerializedName
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query
import retrofit2.http.QueryMap

interface ApiService {
    @GET("mobileapi/checklogin.php")
    suspend fun login(
        @Query("empid") empId: String,
        @Query("password") password: String
    ): LoginResponse

    @GET("mobileapi/dashboardstatics.php")
    suspend fun dashboard(
        @Query("empid") empid: String
    )

    @GET("mobileapi/inquiry-filter.php")
    suspend fun inquiry(
        @Query("empid") empid: String,
        @Query("callstatus") callStatus: String
    ): List<FlterResponse>

    @GET("mobileapi/inquiry-edit.php")
    suspend fun editInquiry(
        @QueryMap params: Map<String, String>
    ): InquiryEditResponse

    @GET("mobileapi/inquiry-add.php")
    suspend fun addInquiry(
        @Query("empid") empId: String?,
        @Query("fullname") fullname: String?,
        @Query("email") email: String?,
        @Query("callstatus") callStatus: String?,
        @Query("followupdate") followUpDate: String?,
        @Query("followuptime") followUpTime: String?,
        @Query("leadsource") leadSource: String?,
        @Query("project") project: String?,
        @Query("address") address: String?,
        @Query("city") city: String?,
        @Query("state") state: String?,
        @Query("pincode") pincode: String?,
        @Query("profession") profession: String?,
        @Query("mobile") mobile: String?,
        @Query("budget") budget: String?,
        @Query("meetagenda") meetAgenda: String?,
        @Query("meetdate") meetDate: String?,
        @Query("meettime") meetTime: String?,
        @Query("meetingstatus") meetingStatus: String?,
        @Query("meetaddress") meetAddress: String?,
        @Query("meetcity") meetCity: String?,
        @Query("meetstate") meetState: String?,
        @Query("meetlink") meetLink: String?,
        @Query("remark") remark: String?
    ): InquiryResponse


    @GET("mobileapi/login-record.php")
    suspend fun loginRecord(
        @Query("empid") empid: String
    ): List<LoginRecordModel>

    @GET("mobileapi/attendanceyear.php")
    suspend fun AttendanceYear(
        @Query("empid") empid: String
    ): List<AttendanceYear>

    @GET("mobileapi/attendancemonth.php")
    suspend fun AttendanceMonth(
        @Query("empid") empid: String,
        @Query("year") year: String
    ): List<AttendanceMonth>

    @GET("mobileapi/insert-comment.php")
    suspend fun AddRemarks(
        @Query("leadid") leadid: String,
        @Query("remark") remark: String
    ): AddReamrksResponse


    @GET("mobileapi/inquiry-remarks.php")
    suspend fun RemarksData(
        @Query("leadid") leadid: String
    ): List<RemarkDataResponse>

    @GET("mobileapi/forgot-password.php")
    suspend fun ForgotPassword(
        @Query("empid") empid: String
    ): ForogotPasswordResponse

    @GET("mobileapi/dashboardstatics.php")
    suspend fun DashboradStatics(
        @Query("empid") empid: String
    ): List<DashboardStaticsResponse>


    @GET("mobileapi/schedule-call.php")
    suspend fun sheduleCall(
        @Query("investorid") investorId: String,
        @Query("name") name: String,
        @Query("email") email: String,
        @Query("phone") phone: String,
        @Query("slot") slot: String,
        @Query("call_date") call_date: String,
        @Query("call_time") call_time: String
    ): SheduleCallRes


    @POST("mobileapi/checkin")
    suspend fun checkIn(@Body request: CheckInOutRequest): Response<Unit>

    @POST("mobileapi/checkout")
    suspend fun checkOut(@Body request: CheckInOutRequest): Response<Unit>

    @GET("mobileapi/total-time")
    suspend fun getTotalTime(
        @Query("user_id") userId: String,
        @Query("date") date: String
    ): Response<TotalTimeResponse>


    @GET("mobileapi/totalduration.php")
    suspend fun getTotalDuration(
        @Query("empid") empId: String,
        @Query("emp_num") empNum: String,
        @Query("date") date: String
    ): TotalDurationResponse


    @GET("mobileapi/recording.php")
    suspend fun getRecordings(
        @Query("leadid") leadId: String,
//        @Query("emply") emply: String
    ): List<RecordingResponse>

    @GET("recording.php")
    suspend fun getRecording(@Query("leadid") leadId: String): ResponseBody


    @GET("calllog_api/checknumber.php")
    suspend fun checkNumber(
        @Query("number") number: String
    ): CheckResponse

    @GET("calllog_api/insertnumber.php")
    suspend fun getCallDetails(
        @Query("callernumber") callerNumber: String,
        @Query("destinationnumber") destinationNumber: String,
        @Query("answerSTime") answerSTime: String
    ): CallDetailsResponse
}