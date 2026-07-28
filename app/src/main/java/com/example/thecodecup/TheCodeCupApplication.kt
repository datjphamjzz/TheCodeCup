package com.example.thecodecup

import android.app.Application
import com.example.thecodecup.di.AppContainer

class TheCodeCupApplication : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
