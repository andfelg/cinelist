package com.example.cinelist.notifications

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.cinelist.data.local.MovieDatabase
import com.example.cinelist.data.repository.SavedMovieRepository

class PendingMoviesWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        return try {
            val database = MovieDatabase.getInstance(applicationContext)
            val pendingCount = SavedMovieRepository(database.movieSavedDao())
                .countPendingMovies()

            android.util.Log.d("PendingMoviesWorker", "Películas pendientes: $pendingCount")

            if (pendingCount > 0) {
                NotificationHelper.showPendingMoviesNotification(
                    applicationContext,
                    pendingCount
                )
            }

            Result.success()
        } catch (e: Exception) {
            android.util.Log.e("PendingMoviesWorker", "Error al revisar pendientes", e)
            Result.retry()
        }
    }

    companion object {
        const val UNIQUE_WORK_NAME = "daily_pending_movies_reminder"
    }
}
