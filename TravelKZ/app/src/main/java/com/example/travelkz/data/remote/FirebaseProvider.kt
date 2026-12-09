package com.example.travelkz.data.remote

import android.content.Context
import com.example.travelkz.BuildConfig
import com.google.firebase.FirebaseApp

class FirebaseProvider(context: Context) {
    val isAvailable: Boolean = initialize(context)

    private fun initialize(context: Context): Boolean {
        if (!BuildConfig.HAS_GOOGLE_SERVICES) return false
        return try {
            val existing = FirebaseApp.getApps(context)
            if (existing.isNotEmpty()) return true
            FirebaseApp.initializeApp(context) != null
        } catch (_: Throwable) {
            false
        }
    }
}
