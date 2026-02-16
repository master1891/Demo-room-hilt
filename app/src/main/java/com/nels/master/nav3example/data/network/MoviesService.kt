package com.nels.master.nav3example.data.network

import com.nels.master.nav3example.data.network.home.MoviesResponse
import com.nels.master.nav3example.data.network.home.RemoteMovie
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class MoviesService(
    private val client: HttpClient
) {
        suspend fun fetchMoviesPopularMovies(): MoviesResponse {
            return client
                .get("/3/discover/movie"){
                    parameter("sort_by", "popularity.desc")
                }
                .body<MoviesResponse>()
        }

        suspend fun fetchMovieById(idMovie: Int): RemoteMovie {
            return client
                .get("/3/movie/$idMovie")
                .body<RemoteMovie>()
        }



}