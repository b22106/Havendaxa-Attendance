package com.example.havendaxa_attendance.ViewModelFactory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.havendaxa_attendance.Repository.DurationRepository
import com.example.havendaxa_attendance.ViewModel.DurationViewModel


class DurationViewModelFactory(private val repository: DurationRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DurationViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DurationViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
