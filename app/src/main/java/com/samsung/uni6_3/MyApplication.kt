package com.samsung.uni6_3

import android.app.Application
import com.samsung.uni6_3.di.AppContainer

class MyApplication : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
