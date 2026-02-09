//package com.example.havendaxa_attendance.ViewModel
//import androidx.compose.runtime.MutableState
//import androidx.compose.runtime.State
//import androidx.compose.runtime.mutableStateOf
//import androidx.lifecycle.ViewModel
//import java.time.LocalDate
//import java.time.LocalTime
//import java.time.format.DateTimeFormatter
//
//data class Meeting(
//    val id: String = (0..100000).random().toString(), // Simple ID generation
//    val date: LocalDate,
//    val time: LocalTime,
//    val clientName: String,
//    val phoneNumber: String,
//    val isOnline: Boolean,
//    val linkOrAddress: String,
//    var isCompleted: Boolean = false
//)
//
//class MeetingSchedulerViewModel : ViewModel() {
//
//    private val _selectedDate: MutableState<LocalDate> = mutableStateOf(LocalDate.now())
//    val selectedDate: State<LocalDate> = _selectedDate
//
//    private val _showAddMeetingForm: MutableState<Boolean> = mutableStateOf(false)
//    val showAddMeetingForm: State<Boolean> = _showAddMeetingForm
//
//    private val _meetings: MutableState<List<Meeting>> = mutableStateOf(emptyList())
//    val meetings: State<List<Meeting>> = _meetings
//
//    private val _newMeetingClientName: MutableState<String> = mutableStateOf("")
//    val newMeetingClientName: State<String> = _newMeetingClientName
//
//    private val _newMeetingPhoneNumber: MutableState<String> = mutableStateOf("")
//    val newMeetingPhoneNumber: State<String> = _newMeetingPhoneNumber
//
//    private val _newMeetingIsOnline: MutableState<Boolean> = mutableStateOf(true)
//    val newMeetingIsOnline: State<Boolean> = _newMeetingIsOnline
//
//    private val _newMeetingLinkOrAddress: MutableState<String> = mutableStateOf("")
//    val newMeetingLinkOrAddress: State<String> = _newMeetingLinkOrAddress
//
//    private val _newMeetingTime: MutableState<LocalTime?> = mutableStateOf(null)
//    val newMeetingTime: State<LocalTime?> = _newMeetingTime
//
//    private val _showTimePickerDialog: MutableState<Boolean> = mutableStateOf(false)
//    val showTimePickerDialog: State<Boolean> = _showTimePickerDialog
//
//    private val _errorMessage: MutableState<String?> = mutableStateOf(null)
//    val errorMessage: State<String?> = _errorMessage
//
//    fun selectDate(date: LocalDate) {
//        _selectedDate.value = date
//        // Hide form when date changes, if you want.
//        _showAddMeetingForm.value = false
//        _errorMessage.value = null
//    }
//
//    fun canAddMeeting(): Boolean {
//        // 1. No current date to previous date then add meeting button hide
//        return _selectedDate.value >= LocalDate.now()
//    }
//
//    fun showAddMeetingForm() {
//        _showAddMeetingForm.value = true
//        // Reset form fields
//        _newMeetingClientName.value = ""
//        _newMeetingPhoneNumber.value = ""
//        _newMeetingIsOnline.value = true
//        _newMeetingLinkOrAddress.value = ""
//        _newMeetingTime.value = null
//        _errorMessage.value = null
//    }
//
//    fun hideAddMeetingForm() {
//        _showAddMeetingForm.value = false
//    }
//
//    fun onClientNameChange(name: String) {
//        _newMeetingClientName.value = name
//    }
//
//    fun onPhoneNumberChange(number: String) {
//        _newMeetingPhoneNumber.value = number
//    }
//
//    fun onIsOnlineChange(isOnline: Boolean) {
//        _newMeetingIsOnline.value = isOnline
//        _newMeetingLinkOrAddress.value = "" // Clear the other field when switching
//    }
//
//    fun onLinkOrAddressChange(value: String) {
//        _newMeetingLinkOrAddress.value = value
//    }
//
//    fun showTimePicker() {
//        _showTimePickerDialog.value = true
//    }
//
//    fun hideTimePicker() {
//        _showTimePickerDialog.value = false
//    }
//
//    fun onTimeSelected(hour: Int, minute: Int) {
//        _newMeetingTime.value = LocalTime.of(hour, minute)
//        hideTimePicker()
//    }
//
//    fun addMeeting() {
//        if (_newMeetingClientName.value.isBlank()) {
//            _errorMessage.value = "Client Name cannot be empty."
//            return
//        }
//        if (_newMeetingPhoneNumber.value.isBlank()) {
//            _errorMessage.value = "Phone Number cannot be empty."
//            return
//        }
//        if (_newMeetingTime.value == null) {
//            _errorMessage.value = "Please select a time for the meeting."
//            return
//        }
//        if (_newMeetingLinkOrAddress.value.isBlank()) {
//            _errorMessage.value = if (_newMeetingIsOnline.value) "Meeting Link cannot be empty." else "Meeting Address cannot be empty."
//            return
//        }
//
//        // 2. Same time match then no schedule meeting (for the selected date)
//        val selectedDateMeetings = _meetings.value.filter { it.date == _selectedDate.value }
//        val newMeetingTime = _newMeetingTime.value
//        if (selectedDateMeetings.any { it.time == newMeetingTime }) {
//            _errorMessage.value = "A meeting is already scheduled at this time on ${_selectedDate.value.format(DateTimeFormatter.ofPattern("dd MMM yyyy"))}."
//            return
//        }
//
//        val newMeeting = Meeting(
//            date = _selectedDate.value,
//            time = newMeetingTime!!,
//            clientName = _newMeetingClientName.value,
//            phoneNumber = _newMeetingPhoneNumber.value,
//            isOnline = _newMeetingIsOnline.value,
//            linkOrAddress = _newMeetingLinkOrAddress.value
//        )
//        _meetings.value = _meetings.value + newMeeting
//        hideAddMeetingForm()
//        _errorMessage.value = null
//    }
//
//    fun completeMeeting(meeting: Meeting) {
//        _meetings.value = _meetings.value.map {
//            if (it.id == meeting.id) it.copy(isCompleted = true) else it
//        }
//    }
//
//    fun rescheduleMeeting(meeting: Meeting, newDate: LocalDate, newTime: LocalTime) {
//        // Check for time conflicts at the new date and time
//        val targetDateMeetings = _meetings.value.filter { it.date == newDate && it.id != meeting.id }
//        if (targetDateMeetings.any { it.time == newTime }) {
//            _errorMessage.value = "A meeting is already scheduled at ${newTime.format(DateTimeFormatter.ofPattern("hh:mm a"))} on ${newDate.format(DateTimeFormatter.ofPattern("dd MMM yyyy"))}."
//            return
//        }
//
//        _meetings.value = _meetings.value.map {
//            if (it.id == meeting.id) it.copy(date = newDate, time = newTime, isCompleted = false) else it
//        }
//        _errorMessage.value = null
//    }
//
//    fun clearErrorMessage() {
//        _errorMessage.value = null
//    }
//}