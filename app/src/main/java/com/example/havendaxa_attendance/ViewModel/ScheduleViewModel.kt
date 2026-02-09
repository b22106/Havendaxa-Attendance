package com.example.havendaxa_attendance.ViewModel

import androidx.lifecycle.*
import com.example.havendaxa_attendance.Data.SheduleCallRes
import com.example.havendaxa_attendance.Repository.ScheduleCallRepository
import kotlinx.coroutines.launch

class ScheduleViewModel(private val repository: ScheduleCallRepository) : ViewModel() {

    private val _scheduleResponse = MutableLiveData<SheduleCallRes?>()
    val scheduleResponse: LiveData<SheduleCallRes?> get() = _scheduleResponse

    fun scheduleCall(
        investorId: String,
        name: String,
        email: String,
        phone: String,
        slot: String,
        callDate: String,
        callTime: String
    ) {
        viewModelScope.launch {
            val response = repository.scheduleCall(investorId, name, email, phone, slot, callDate, callTime)
            _scheduleResponse.postValue(response)
        }
    }
}
