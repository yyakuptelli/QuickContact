package com.example.quickcontact

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class ContactApplication : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}