package com.example.rebuildkz

import android.app.Application

class ReBuildKZApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
