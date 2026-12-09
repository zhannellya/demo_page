package com.example.travelkz

import android.app.Application
import com.example.travelkz.di.AppContainer

class TravelKZApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
