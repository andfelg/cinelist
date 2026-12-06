package com.example.cinelist.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "saved_movies")
data class MovieSaved(
    @PrimaryKey val id: String,
    val title: String,
    val year: String,
    val type: String,
    val poster: String,
    val isWatched: Boolean = false,
    val userRating: Double? = null,
    val rated: String? = null,
    val released: String? = null,
    val runtime: String? = null,
    val genre: String? = null,
    val director: String? = null,
    val writer: String? = null,
    val actors: String? = null,
    val plot: String? = null,
    val language: String? = null,
    val country: String? = null,
    val awards: String? = null,
    val imdbRating: String? = null
) {
    init {
        require(userRating == null || userRating in 1.0..5.0) {
            "La calificación debe estar entre 1 y 5"
        }
    }
}