package com.example.cinelist.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query


@Dao
interface MovieSavedDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(movie: MovieSaved)

    @Query("SELECT EXISTS(SELECT 1 FROM saved_movies WHERE id = :id)")
    suspend fun isSaved(id: String): Boolean

    @Query("SELECT * FROM saved_movies WHERE id = :id")
    suspend fun getById(id: String): MovieSaved?

    @Query("SELECT * FROM saved_movies ORDER BY title ASC")
    suspend fun getAll(): List<MovieSaved>

    @Query("SELECT COUNT(*) FROM saved_movies WHERE isWatched = 0")
    suspend fun countPending(): Int

    @Query("DELETE FROM saved_movies WHERE id = :id")
    suspend fun deleteById(id: String): Int

    @Query("UPDATE saved_movies SET isWatched = :isWatched WHERE id = :id")
    suspend fun updateWatchedState(id: String, isWatched: Boolean): Int

    @Query("UPDATE saved_movies SET userRating = :rating WHERE id = :id")
    suspend fun updateRatingRow(id: String, rating: Double?): Int

    suspend fun updateRating(id: String, rating: Double?): Boolean {
        require(rating == null || rating in 1.0..5.0) {
            "La calificación debe estar entre 1 y 5"
        }
        return updateRatingRow(id, rating) > 0
    }
}
