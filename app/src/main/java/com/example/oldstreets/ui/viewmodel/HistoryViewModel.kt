package com.example.oldstreets.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.oldstreets.data.repository.HistoryRepository
import com.example.oldstreets.domain.model.HistoricalPhoto
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HistoryViewModel(
    private val historyRepository: HistoryRepository
): ViewModel() {

    private var _photos = MutableStateFlow<List<HistoricalPhoto>>(emptyList())
    val photos: StateFlow<List<HistoricalPhoto>> = _photos

    private val _selectedPhoto = MutableStateFlow<HistoricalPhoto?>(null)
    val selectedPhoto: StateFlow<HistoricalPhoto?> = _selectedPhoto.asStateFlow()

    fun selectPhoto(photo: HistoricalPhoto) {
        _selectedPhoto.value = photo
    }

    init {
        loadHistory()
    }

    private fun loadHistory() {
        viewModelScope.launch {
            _photos.value = historyRepository.getAll()
        }
    }

    fun deletePhoto(photoId: Int) {
        viewModelScope.launch {
            historyRepository.deletePhotoWhereId(photoId)
            loadHistory()
        }
    }

    fun clearAll() {
        viewModelScope.launch {
            historyRepository.clearAll()
            _photos.value = emptyList()
        }
    }
}