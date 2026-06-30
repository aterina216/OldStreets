package com.example.oldstreets.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import com.example.oldstreets.data.datastore.PreferencesKeys
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SettingsRepository(private val dataStore: DataStore<Preferences>) {

    val darkMode: Flow<String> = dataStore.data.map { prefes ->
        prefes[PreferencesKeys.DARK_MODE] ?: "light"
    }

    val start_activity: Flow<String> = dataStore.data.map {
        prefs -> prefs[PreferencesKeys.start_activity] ?: "home"
    }

    val isNotificationsEnabled: Flow<Boolean> = dataStore.data.map {
        prefs ->
        prefs[PreferencesKeys.NOTIFICATIONS_ENABLED] ?: true
    }

    suspend fun setDarkMode(theme: String) {
        dataStore.edit { prefs ->
            prefs[PreferencesKeys.DARK_MODE] = theme
        }
    }

    suspend fun setStartActivity(path: String) {
        dataStore.edit { prefs ->
            prefs[PreferencesKeys.start_activity] = path
        }
    }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        dataStore.edit { prefs ->
            prefs[PreferencesKeys.NOTIFICATIONS_ENABLED] = enabled
        }
    }
}