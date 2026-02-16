package com.nels.master

import android.app.Application
import com.nels.master.nav3example.di.initKoin
import dagger.hilt.android.HiltAndroidApp

class Nav3App: Application(){
    override fun onCreate() {
        super.onCreate()
    }
}

