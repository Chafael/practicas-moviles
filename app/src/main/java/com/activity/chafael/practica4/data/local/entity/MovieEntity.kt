package com.activity.chafael.practica4.domain.model

data class Movie(
    val id: String,
    val title: String,
    val year: String,
    val poster: String,
    val plot: String = "",
    val director: String = "",
    val actors: String = "",
    val rating: String = "",
    val genre: String = "",
    val runtime: String = "",
    var isFavorite: Boolean = false
)