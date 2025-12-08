package com.activity.chafael.practica4.ui.screens.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.activity.chafael.practica4.data.repository.MovieRepository
import com.activity.chafael.practica4.domain.model.Movie
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class DetailsUiState(
    val isLoading: Boolean = false,
    val movie: Movie? = null,
    val error: String? = null
)

class DetailsViewModel(
    private val repository: MovieRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DetailsUiState())
    val uiState: StateFlow<DetailsUiState> = _uiState.asStateFlow()

    fun loadMovieDetails(imdbId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            repository.getMovieDetails(imdbId)
                .onSuccess { movie ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        movie = movie
                    )
                }
                .onFailure { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = exception.message ?: "Error desconocido"
                    )
                }
        }
    }

    fun toggleFavorite() {
        val currentMovie = _uiState.value.movie ?: return

        viewModelScope.launch {
            if (currentMovie.isFavorite) {
                repository.removeFromFavorites(currentMovie.id)
            } else {
                repository.addToFavorites(currentMovie)
            }

            _uiState.value = _uiState.value.copy(
                movie = currentMovie.copy(isFavorite = !currentMovie.isFavorite)
            )
        }
    }
}