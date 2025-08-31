package com.example.thumbnailer.app

import android.app.Application
import com.example.thumbnailer.di.initKoin
import org.koin.android.ext.koin.androidContext

class Application: Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@Application)
        }
    }
}