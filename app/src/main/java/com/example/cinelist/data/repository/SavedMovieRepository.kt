package com.example.cinelist.data.repository

import com.example.cinelist.data.local.MovieSaved
import com.example.cinelist.data.local.MovieSavedDao

class SavedMovieRepository(
    private val movieSavedDao: MovieSavedDao
) {
    suspend fun getSavedMovies(): List<MovieSaved> =
        movieSavedDao.getAll()

    suspend fun countPendingMovies(): Int =
        movieSavedDao.countPending()

    suspend fun getSavedMovie(imdbId: String): MovieSaved? =
        movieSavedDao.getById(imdbId)

    suspend fun saveMovie(movie: MovieSaved) =
        movieSavedDao.save(movie)

    suspend fun deleteMovie(imdbId: String): Boolean =
        movieSavedDao.deleteById(imdbId) > 0

    suspend fun updateWatchedState(imdbId: String, isWatched: Boolean) =
        movieSavedDao.updateWatchedState(imdbId, isWatched)

    suspend fun updateRating(imdbId: String, rating: Double): Boolean =
        movieSavedDao.updateRating(imdbId, rating)
}
