package com.activity.chafael.practica4.ui.screens.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.activity.chafael.practica4.data.repository.MovieRepository
import com.activity.chafael.practica4.domain.model.Movie
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class SearchUiState(
    val isLoading: Boolean = false,
    val movies: List<Movie> = emptyList(),
    val error: String? = null,
    val searchQuery: String = ""
)

class SearchViewModel(
    private val repository: MovieRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    init {
        // Búsqueda inicial
        searchMovies("Batman")
    }

    fun searchMovies(query: String) {
        if (query.isBlank()) return

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null,
                searchQuery = query
            )

            repository.searchMovies(query)
                .onSuccess { movies ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        movies = movies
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

    fun toggleFavorite(movie: Movie) {
        viewModelScope.launch {
            if (movie.isFavorite) {
                repository.removeFromFavorites(movie.id)
            } else {
                // Necesitamos obtener los detalles completos antes de guardar
                repository.getMovieDetails(movie.id)
                    .onSuccess { detailedMovie ->
                        repository.addToFavorites(detailedMovie)
                    }
            }

            // Actualizar el estado local
            _uiState.value = _uiState.value.copy(
                movies = _uiState.value.movies.map {
                    if (it.id == movie.id) {
                        it.copy(isFavorite = !it.isFavorite)
                    } else {
                        it
                    }
                }
            )
        }
    }
}