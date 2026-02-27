package com.cibertec.movieapp.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cibertec.movieapp.data.MovieRepository
import com.cibertec.movieapp.networking.Movie
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MovieViewModel(
    private val repository: MovieRepository
) : ViewModel() {

    private val _movies = MutableStateFlow<List<Movie>>(emptyList())
    val movies: StateFlow<List<Movie>> = _movies

    fun loadMovies(apiKey: String) {
        viewModelScope.launch {
            try {
                _movies.value = repository.getPopularMovies(apiKey)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}