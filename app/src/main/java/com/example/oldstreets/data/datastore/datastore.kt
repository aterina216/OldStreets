package com.example.oldstreets.data.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

object datastore {
    val Context.dataStore: DataStore<Preferences> by preferencesDataStore("settings")
}