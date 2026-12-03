package com.example.cinelist.data.remote


data class MoviesByNameResponse(
    val Search: List<Movie>?,
    val totalResults: String?,
    val Response: String? = null,
    val Error: String? = null
)

// cuando se carga el detalle de una peli

data class MovieDetailResponse(
    val Title: String,
    val Year: String,
    val imdbID: String,
    val Type: String,
    val Poster: String,
    val Response: String? = null,
    val Error: String? = null,
    val Rated: String? = null,
    val Released: String? = null,
    val Runtime: String? = null,
    val Genre: String? = null,
    val Director: String? = null,
    val Writer: String? = null,
    val Actors: String? = null,
    val Plot: String? = null,
    val Language: String? = null,
    val Country: String? = null,
    val Awards: String? = null,
    val imdbRating: String? = null,
)

// cuando se listan las pelis al buscarlas
data class Movie(
    val Title: String,
    val Year: String,
    val imdbID: String,
    val Type: String,
    val Poster: String,
)