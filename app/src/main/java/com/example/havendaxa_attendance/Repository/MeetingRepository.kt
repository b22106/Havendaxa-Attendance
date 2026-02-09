package com.example.havendaxa_attendance.Repository
import com.example.havendaxa_attendance.Data.Meeting
import com.example.havendaxa_attendance.Interface.TaskApiService



class MeetingRepository(private val apiService: TaskApiService) {

    suspend fun getAllMeetings(empId: String): Result<List<Meeting>> {
        return try {
            val response = apiService.getAllMeetings(empId)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to fetch meetings: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun createMeeting(empId: String, params: Map<String, String>): Result<Unit> {
        return try {
            val response = apiService.scheduleNewMeeting(
                empId = empId,
                date = params.getValue("date"),
                time = params.getValue("time"),
                clientName = params.getValue("clientName"),
                phone = params.getValue("phone"),
                description = params.getValue("description"),
                meetingLink = params.getValue("meetingLink"),
                address = params.getValue("address"),
                meetingType = params.getValue("meetingType")
            )
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Failed to create meeting: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateMeeting(empId: String, params: Map<String, String>): Result<Unit> {
        return try {
            val response = apiService.updateMeeting(
                meetingId = params.getValue("meetingId"),
                empId = empId,
                date = params.getValue("date"),
                time = params.getValue("time"),
                clientName = params.getValue("clientName"),
                phone = params.getValue("phone"),
                description = params.getValue("description"),
                meetingLink = params.getValue("meetingLink"),
                address = params.getValue("address"),
                meetingType = params.getValue("meetingType"),
                status = params.getValue("status")
            )
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Failed to update meeting: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}