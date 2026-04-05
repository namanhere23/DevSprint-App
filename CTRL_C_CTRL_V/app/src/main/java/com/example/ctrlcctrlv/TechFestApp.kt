package com.example.ctrlcctrlv

import android.app.Application
import timber.log.Timber

class TechFestApp : Application() {
    override fun onCreate() {
        super.onCreate()
        Timber.plant(Timber.DebugTree())
    }
}
