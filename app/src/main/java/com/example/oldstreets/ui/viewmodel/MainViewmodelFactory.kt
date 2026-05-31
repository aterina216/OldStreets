package com.example.oldstreets.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.oldstreets.data.repository.FavoriteRepository
import com.example.oldstreets.data.repository.HistoryRepository
import com.example.oldstreets.domain.repository.AddressRepository
import com.example.oldstreets.domain.repository.PhotoRepository

class MainViewmodelFactory(private val repo: AddressRepository,
    private val photoRepository: PhotoRepository,
    private val historyRepository: HistoryRepository,
    private val favoriteRepository: FavoriteRepository): ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MainViewModel(repo, photoRepository, historyRepository,
            favoriteRepository) as T
    }
}