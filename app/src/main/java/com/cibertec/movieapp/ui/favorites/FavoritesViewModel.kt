package com.cibertec.movieapp.ui.favorites

import androidx.lifecycle.*
import com.cibertec.movieapp.data.MovieRepository
import com.cibertec.movieapp.data.local.FavoriteDao
import com.cibertec.movieapp.data.local.FavoriteMovie
import kotlinx.coroutines.launch

class FavoritesViewModel(
    private val repository: MovieRepository
) : ViewModel() {

    private val _favorites = MutableLiveData<List<FavoriteMovie>>()
    val favorites: LiveData<List<FavoriteMovie>> = _favorites

    fun loadFavorites(userId: Int) {
        viewModelScope.launch {
            _favorites.value = repository.getFavoritesByUser(userId)
        }
    }

    fun deleteFavorite(movieId: Int, userId: Int) {
        viewModelScope.launch {
            repository.removeFavorite(movieId, userId)
            loadFavorites(userId)
        }
    }
}