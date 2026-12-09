package com.example.rebuildkz.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.rebuildkz.util.Constants
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = Constants.PREFS_NAME)

class SessionStore(private val context: Context) {
    private val userIdKey = longPreferencesKey("user_id")

    val userId: Flow<Long> = context.dataStore.data.map { prefs ->
        prefs[userIdKey] ?: 0L
    }

    suspend fun setUserId(id: Long) {
        context.dataStore.edit { it[userIdKey] = id }
    }

    suspend fun clear() {
        context.dataStore.edit { it.remove(userIdKey) }
    }
}
