package com.example.catfactssharedviewmodel

import android.app.Application

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        KoinInitializer().startKoin()
    }
}