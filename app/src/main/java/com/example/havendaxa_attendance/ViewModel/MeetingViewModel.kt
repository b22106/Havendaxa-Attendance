package com.example.havendaxa_attendance.ViewModel
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.havendaxa_attendance.Data.Meeting
import com.example.havendaxa_attendance.Repository.MeetingRepository
import com.example.havendaxa_attendance.objectt.RetrofitClientApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.format.DateTimeFormatter

class MeetingViewModel : ViewModel() {

    private val repository = MeetingRepository(RetrofitClientApi.api)
    private val empId = "HDVS01"

    private val _meetings = MutableStateFlow<List<Meeting>>(emptyList())
    val meetings: StateFlow<List<Meeting>> = _meetings.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        fetchAllMeetings()
    }

    fun fetchAllMeetings() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            val result = repository.getAllMeetings(empId)
            result.onSuccess {
                _meetings.value = it
            }.onFailure {
                _error.value = "Error fetching meetings: ${it.message}"
            }
            _isLoading.value = false
        }
    }

    fun addOrUpdateMeeting(
        isEditing: Boolean,
        meetingData: Map<String, String>
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            val result = if (isEditing) {
                repository.updateMeeting(empId, meetingData)
            } else {
                repository.createMeeting(empId, meetingData)
            }

            result.onSuccess {
                fetchAllMeetings() // Refresh the list on success
            }.onFailure {
                _error.value = "Operation failed: ${it.message}"
            }
            fetchAllMeetings()
        }
    }

    fun deleteMeeting(meeting: Meeting) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                delay(300) // Simulate network/database operation

                // Filter out the deleted meeting from the list
                _meetings.value = _meetings.value.filter { it.id != meeting.id }
            } catch (e: Exception) {
                _error.value = "Failed to delete meeting: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }



    @RequiresApi(Build.VERSION_CODES.O)
    fun toggleMeetingCompletion(meeting: Meeting) {
        viewModelScope.launch {
            val updatedStatus = if (meeting.isCompleted) "scheduled" else "completed"
            val params = mapOf(
                "meetingId" to meeting.id,
                "date" to meeting.date.format(DateTimeFormatter.ISO_LOCAL_DATE),
                "time" to meeting.time.format(DateTimeFormatter.ofPattern("HH:mm")),
                "clientName" to meeting.clientName,
                "phone" to meeting.phoneNumber,
                "description" to meeting.description,
                "meetingLink" to (meeting.link ?: ""),
                "address" to (meeting.address ?: ""),
                "meetingType" to if(meeting.isOnline) "online" else "offline",
                "status" to updatedStatus
            )
            addOrUpdateMeeting(isEditing = true, meetingData = params)
        }
    }
}