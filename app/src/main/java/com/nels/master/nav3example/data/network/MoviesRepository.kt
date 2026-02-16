package com.nels.master.nav3example.data.network

import com.nels.master.nav3example.data.network.home.RemoteMovie
import com.nels.master.nav3example.domain.Movie
import javax.inject.Inject

class MoviesRepository @Inject constructor(
    private val moviesService: MoviesService
) {

    suspend fun fetchMovieDetail(idMovie: Int): Movie {
        return moviesService.fetchMovieById(idMovie).toDomainMovie()
    }

    suspend fun fetchMovies() =
        moviesService.fetchMoviesPopularMovies().results.map { it.toDomainMovie() }

}


fun RemoteMovie.toDomainMovie(): Movie {
    return Movie(
        id = id,
        title = title,
        posterPath = "https://image.tmdb.org/t/p/w185/$posterPath",
        overview = overview,
        releaseDate = releaseDate,
        backdrop = backdropPath?.let { "https://image.tmdb.org/t/p/w780/$posterPath" },
        originalTitle = originalTitle,
        originalLanguage = originalLanguage,
        popularity = popularity,
        voteAverage = voteAverage,
        isFavorite = false
    )
}