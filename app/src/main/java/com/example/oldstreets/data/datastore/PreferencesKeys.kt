package com.example.oldstreets.data.datastore

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object PreferencesKeys {
    val DARK_MODE = stringPreferencesKey("theme")
    val start_activity = stringPreferencesKey("start")
    val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
}