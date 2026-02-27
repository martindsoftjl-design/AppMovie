package com.cibertec.movieapp.data

import com.cibertec.movieapp.networking.MovieApi
import com.cibertec.movieapp.networking.Movie
import com.cibertec.movieapp.data.local.FavoriteDao
import com.cibertec.movieapp.data.local.FavoriteMovie

class MovieRepository(
    private val movieApi: MovieApi,
    private val favoriteDao: FavoriteDao
) {

    // API
    suspend fun getPopularMovies(apiKey: String) =
        movieApi.getPopularMovies(apiKey).results

    // Room - Favoritos
    suspend fun addFavorite(movie: FavoriteMovie) {
        favoriteDao.insert(movie)
    }

    suspend fun getFavoritesByUser(userId: Int): List<FavoriteMovie> {
        return favoriteDao.getByUser(userId)
    }

    suspend fun removeFavorite(movieId: Int, userId: Int) {
        favoriteDao.delete(movieId, userId)
    }
}