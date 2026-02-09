package com.example.havendaxa_attendance.ViewModelFactory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.havendaxa_attendance.Repository.EnquiryRepo
import com.example.havendaxa_attendance.ViewModel.EquiryViewModel


class EnquiryViewModelFactory(private val repository: EnquiryRepo) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(EquiryViewModel::class.java)) {
            return EquiryViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
