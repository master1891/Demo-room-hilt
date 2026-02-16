package com.nels.master.nav3example.di

import android.content.Context
import androidx.room.Room
import com.nels.master.nav3example.data.local.database.UserDao
import com.nels.master.nav3example.data.local.database.UserDatabase
import com.nels.master.nav3example.data.network.MoviesRepository
import com.nels.master.nav3example.data.network.MoviesService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.URLProtocol.Companion.HTTPS
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun getDbBuilder(@ApplicationContext context: Context): UserDatabase {
        return Room.databaseBuilder(context, UserDatabase::class.java, "userDatabase").build()
    }

    @Provides
    @Singleton
    fun provideUserDao(database: UserDatabase): UserDao {
        return database.getUserDao()
    }

    @Provides
    @Singleton
    fun provideHttpClient(): HttpClient {
        return HttpClient {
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

    @Provides
    @Singleton
    fun providesMoviesService(client: HttpClient): MoviesService {
        return MoviesService(client)
    }

    @Provides
    @Singleton
    fun provideMoviesRepository(moviesService: MoviesService): MoviesRepository {
        return MoviesRepository(moviesService)
    }


}