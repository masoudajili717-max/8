package com.eight.journal

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class EightApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialize any global configs here
    }
}