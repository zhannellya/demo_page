package com.example.travelkz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.travelkz.di.LocalAppContainer
import com.example.travelkz.ui.navigation.TravelKZNavHost
import com.example.travelkz.ui.theme.TravelKZTheme
import com.example.travelkz.utils.viewModelFactory
import com.example.travelkz.viewmodel.SessionViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val app = application as TravelKZApp
        setContent {
            CompositionLocalProvider(LocalAppContainer provides app.container) {
                val sessionViewModel: SessionViewModel = viewModel(
                    factory = viewModelFactory {
                        SessionViewModel(
                            app.container.prefs,
                            app.container.authRepository,
                            app.container.notificationRepository
                        )
                    }
                )
                val session by sessionViewModel.state.collectAsStateWithLifecycle()
                TravelKZTheme(themeMode = session.themeMode, language = session.language) {
                    Surface(modifier = Modifier.fillMaxSize()) {
                        TravelKZNavHost(sessionViewModel = sessionViewModel)
                    }
                }
            }
        }
    }
}
