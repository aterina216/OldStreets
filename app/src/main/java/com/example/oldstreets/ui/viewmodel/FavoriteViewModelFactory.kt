package com.example.oldstreets.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.oldstreets.data.repository.FavoriteRepository
import kotlin.reflect.KClass

class FavoriteViewModelFactory(private val repo: FavoriteRepository): ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: KClass<T>, extras: CreationExtras): T {
        return FavoriteViewModel(repo) as T
    }
}