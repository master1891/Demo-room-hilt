package com.nels.master.nav3example.di

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.nels.master.nav3example.data.local.database.UserDatabase
import com.nels.master.nav3example.data.network.MoviesRepository
import com.nels.master.nav3example.data.network.MoviesService
import com.nels.master.nav3example.ui.home.HomeViewModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.URLProtocol.Companion.HTTPS
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.android.ext.koin.androidApplication
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {

    single {
        HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                })
            }
            install(DefaultRequest) {
                url {
                    protocol = HTTPS
                    host = "api.themoviedb.org"
                    parameters.append("api_key", "efdb7075831d13ad101cc281333f2a03")
                }
            }
        }
    }

    // Inicializar Room Database
    single {
        Room.databaseBuilder(
            get<Context>(),
            UserDatabase::class.java,
            "userDatabase"
        ).build()
    }


    single {
        get<UserDatabase>().getUserDao()
    }


    viewModelOf(::HomeViewModel)
    factoryOf(::MoviesService)
    factoryOf(::MoviesRepository)


}


fun initKoin(context: Context) {
    startKoin {
        androidContext(context)
        modules(appModule)
    }
}