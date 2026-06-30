package com.example.oldstreets.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.oldstreets.data.repository.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(private val repository: SettingsRepository): ViewModel() {

    val darkMode: StateFlow<String> = repository.darkMode.stateIn(viewModelScope,
        SharingStarted.WhileSubscribed(5000), "light")

    private var _startActivity = MutableStateFlow("home")
    val startActivity: StateFlow<String> = _startActivity

    private var _initialStart = MutableStateFlow<String?>(null)
    val initialStart: StateFlow<String?> = _initialStart

    val isNotificationsEnabled: StateFlow<Boolean> = repository.isNotificationsEnabled
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    init {
        viewModelScope.launch {
            repository.start_activity.collect {
                saved ->
                _startActivity.value = saved
                if(_initialStart.value == null) {
                    _initialStart.value = saved
                }
            }
        }
    }

    fun setDarkMode(theme: String) {
        viewModelScope.launch {
            repository.setDarkMode(theme)
        }
    }

    fun setStartActivity(path: String) {
        viewModelScope.launch {
            repository.setStartActivity(path)
        }
    }

    fun setNotificationsEnabled(enabled: Boolean) {
        viewModelScope.launch {
            repository.setNotificationsEnabled(enabled)
        }
    }
}