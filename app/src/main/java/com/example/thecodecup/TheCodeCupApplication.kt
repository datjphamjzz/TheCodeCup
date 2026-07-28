package com.example.thecodecup

import android.app.Application
import com.example.thecodecup.di.AppContainer
import com.example.thecodecup.di.DefaultAppContainer

class TheCodeCupApplication : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
    }
}
