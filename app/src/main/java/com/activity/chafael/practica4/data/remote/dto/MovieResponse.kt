package com.activity.chafael.practica4.data.remote.dto

import com.google.gson.annotations.SerializedName

// Respuesta para búsqueda de películas
data class SearchResponse(
    @SerializedName("Search")
    val search: List<MovieSearchDto>?,
    @SerializedName("totalResults")
    val totalResults: String?,
    @SerializedName("Response")
    val response: String
)

data class MovieSearchDto(
    @SerializedName("imdbID")
    val imdbID: String,
    @SerializedName("Title")
    val title: String,
    @SerializedName("Year")
    val year: String,
    @SerializedName("Poster")
    val poster: String,
    @SerializedName("Type")
    val type: String
)

// Respuesta para detalles de una película específica
data class MovieDetailDto(
    @SerializedName("imdbID")
    val imdbID: String,
    @SerializedName("Title")
    val title: String,
    @SerializedName("Year")
    val year: String,
    @SerializedName("Poster")
    val poster: String,
    @SerializedName("Plot")
    val plot: String,
    @SerializedName("Director")
    val director: String,
    @SerializedName("Actors")
    val actors: String,
    @SerializedName("imdbRating")
    val rating: String,
    @SerializedName("Genre")
    val genre: String,
    @SerializedName("Runtime")
    val runtime: String,
    @SerializedName("Response")
    val response: String
)