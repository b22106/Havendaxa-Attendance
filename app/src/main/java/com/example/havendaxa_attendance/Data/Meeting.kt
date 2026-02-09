package com.example.havendaxa_attendance.Data


import android.os.Build
import androidx.annotation.RequiresApi
import com.google.gson.annotations.SerializedName
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter


//data class Meeting(
//    val id: String = "",
//    val empid: String = "HDVS01",
//    val clientName: String,
//    val phoneNumber: String,
//    val description: String,
//    val link: String? = null,
//    val address: String? = null,
//    val date: LocalDate,
//    val time: String,
//    val isOnline: Boolean,
//    val isCompleted: Boolean = false,
//   // val meetingImageUri: Uri? = null,
//    val meetingType: String,
//
//)


data class Meeting(
    @SerializedName("meetingid") val id: String,
    @SerializedName("clientname") val clientName: String,
    @SerializedName("phone") val phoneNumber: String,
    @SerializedName("description") val description: String,
    @SerializedName("meeting_link") val link: String?,
    @SerializedName("address") val address: String?,
    @SerializedName("meeting_time") val timeString: String, // "HH:mm"
    @SerializedName("meeting_date") val dateString: String, // "YYYY-MM-DD"
    @SerializedName("meeting_type") val meetingType: String, // "online" or "offline"
    @SerializedName("status") val status: String // "completed" or some other value
) {
    val date: LocalDate
        @RequiresApi(Build.VERSION_CODES.O)
        get() = try {
            LocalDate.parse(dateString, DateTimeFormatter.ISO_LOCAL_DATE)
        } catch (e: Exception) {
            LocalDate.now() // Fallback
        }

    val time: LocalTime
        @RequiresApi(Build.VERSION_CODES.O)
        get() = try {
            LocalTime.parse(timeString, DateTimeFormatter.ofPattern("HH:mm"))
        } catch (e: Exception) {
            LocalTime.MIN // Fallback
        }

    val isOnline: Boolean
        get() = meetingType.equals("online", ignoreCase = true)

    val isCompleted: Boolean
        get() = status.equals("completed", ignoreCase = true)
}


