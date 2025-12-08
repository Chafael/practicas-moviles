package com.activity.chafael.practica4.data.repository

import com.activity.chafael.practica4.data.local.MovieDao
import com.activity.chafael.practica4.data.local.entity.MovieEntity
import com.activity.chafael.practica4.data.remote.ApiService
import com.activity.chafael.practica4.domain.model.Movie
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MovieRepository(
    private val apiService: ApiService,
    private val movieDao: MovieDao,
    private val apiKey: String
) {

    // API Methods
    suspend fun searchMovies(query: String): Result<List<Movie>> {
        return try {
            val response = apiService.searchMovies(apiKey, query)
            if (response.response == "True" && !response.search.isNullOrEmpty()) {
                val movies = response.search.map { dto ->
                    Movie(
                        id = dto.imdbID,
                        title = dto.title,
                        year = dto.year,
                        poster = dto.poster,
                        isFavorite = movieDao.isFavorite(dto.imdbID)
                    )
                }
                Result.success(movies)
            } else {
                Result.failure(Exception("No se encontraron películas"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getMovieDetails(imdbId: String): Result<Movie> {
        return try {
            val response = apiService.getMovieDetails(apiKey, imdbId)
            if (response.response == "True") {
                val movie = Movie(
                    id = response.imdbID,
                    title = response.title,
                    year = response.year,
                    poster = response.poster,
                    plot = response.plot,
                    director = response.director,
                    actors = response.actors,
                    rating = response.rating,
                    genre = response.genre,
                    runtime = response.runtime,
                    isFavorite = movieDao.isFavorite(response.imdbID)
                )
                Result.success(movie)
            } else {
                Result.failure(Exception("No se encontró la película"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Room Methods
    fun getAllFavorites(): Flow<List<Movie>> {
        return movieDao.getAllFavorites().map { entities ->
            entities.map { entity ->
                Movie(
                    id = entity.id,
                    title = entity.title,
                    year = entity.year,
                    poster = entity.poster,
                    plot = entity.plot,
                    director = entity.director,
                    actors = entity.actors,
                    rating = entity.rating,
                    genre = entity.genre,
                    runtime = entity.runtime,
                    isFavorite = true
                )
            }
        }
    }

    suspend fun addToFavorites(movie: Movie) {
        val entity = MovieEntity(
            id = movie.id,
            title = movie.title,
            year = movie.year,
            poster = movie.poster,
            plot = movie.plot,
            director = movie.director,
            actors = movie.actors,
            rating = movie.rating,
            genre = movie.genre,
            runtime = movie.runtime
        )
        movieDao.insertFavorite(entity)
    }

    suspend fun removeFromFavorites(movieId: String) {
        movieDao.deleteFavoriteById(movieId)
    }

    suspend fun isFavorite(movieId: String): Boolean {
        return movieDao.isFavorite(movieId)
    }
}