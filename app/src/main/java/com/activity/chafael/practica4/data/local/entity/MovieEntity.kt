package com.activity.chafael.practica4.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_movies")
data class MovieEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val year: String,
    val poster: String,
    val plot: String,
    val director: String,
    val actors: String,
    val rating: String,
    val genre: String,
    val runtime: String
)