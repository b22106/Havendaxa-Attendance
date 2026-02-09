package com.example.havendaxa_attendance.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asFlow
import androidx.lifecycle.viewModelScope
import com.example.havendaxa_attendance.Data.Task
import com.example.havendaxa_attendance.objectt.RetrofitClientApi


import kotlinx.coroutines.launch

enum class TaskStatus { Pending, AssignTo, Reschedule }

class TaskViewModel : ViewModel() {
    private val _tasks = MutableLiveData<List<Task>>(emptyList())
    val tasks: LiveData<List<Task>> = _tasks
    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading
    var currentTaskId: Int? = null

    fun loadTasks(empId: String = "HDVS01") {
        _isLoading.value = true

        viewModelScope.launch {
            try {
//                _isLoading.value = true
                _tasks.value = RetrofitClientApi.api.getAllTasks(empId)
                _isLoading.value = false
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
    }

    fun saveTask(
        title: String,
        description: String,
        status: String,
        assigntoid: String,
        assigntoname: String,
        startdate: String,
        starttime: String
    ) {
        viewModelScope.launch {
            try {
                if (currentTaskId == null) {
                    RetrofitClientApi.api.insertTask(
                        title,
                        description,
                        status,
                        assigntoid,
                        assigntoname,
                        startdate,
                        starttime
                    )
                } else {
                    RetrofitClientApi.api.updateTask(
                        currentTaskId!!,
                        title,
                        description,
                        status,
                        assigntoid,
                        assigntoname,
                        startdate,
                        starttime
                    )
                }
                currentTaskId = null
                loadTasks(assigntoid)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun editTask(task: Task) {
        currentTaskId = task.taskid
    }
}
