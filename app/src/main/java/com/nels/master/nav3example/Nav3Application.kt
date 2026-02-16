package com.nels.master.nav3example

import android.app.Application
import com.nels.master.nav3example.di.initKoin
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class Nav3Application : Application() {

    override fun onCreate() {
        super.onCreate()

        // Inicializar Koin con el contexto de la aplicación
        initKoin(applicationContext)
    }
}

