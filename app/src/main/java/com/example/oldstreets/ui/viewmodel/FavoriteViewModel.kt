package com.example.oldstreets.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.oldstreets.data.repository.FavoriteRepository
import com.example.oldstreets.domain.model.HistoricalPhoto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FavoriteViewModel(private val repo: FavoriteRepository): ViewModel() {

    private var _photos = MutableStateFlow<List<HistoricalPhoto>>(emptyList())
    val photos: StateFlow<List<HistoricalPhoto>> = _photos

    private var _selectedPhoto = MutableStateFlow<HistoricalPhoto?>(null)
    val selectedPhoto: StateFlow<HistoricalPhoto?> = _selectedPhoto.asStateFlow()

    fun selectedPhoto(photo: HistoricalPhoto) {
        _selectedPhoto.value = photo
    }

    init {
        loadFavorites()
    }

    fun loadFavorites() {
        viewModelScope.launch {
            _photos.value = repo.getAllFavoritesPhoto()
        }
    }

    fun deleteFavorite(id: Int) {
        viewModelScope.launch {
            repo.deleteFavoritePhoto(id)
            loadFavorites()
        }
    }

    fun clearAll() {
        viewModelScope.launch {
            val all = repo.getAllFavoritesPhoto()
            all.forEach { repo.deleteFavoritePhoto(it.id)
            loadFavorites()}
        }
    }
}