package com.example.travelkz

import android.app.Activity
import android.content.Intent
import android.os.Bundle

class LaunchActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_launch)
        window.decorView.post {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
