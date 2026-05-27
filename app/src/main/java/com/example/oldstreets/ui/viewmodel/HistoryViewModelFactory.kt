package com.example.oldstreets.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.oldstreets.data.repository.HistoryRepository

class HistoryViewModelFactory(private val repo: HistoryRepository): ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return HistoryViewModel(repo) as T
    }
}