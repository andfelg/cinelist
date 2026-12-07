package com.example.cinelist.ui.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.cinelist.data.local.MovieDatabase
import com.example.cinelist.data.local.MovieSaved
import com.example.cinelist.data.repository.SavedMovieRepository
import kotlinx.coroutines.launch

class LibraryViewModel(
    private val savedMovieRepository: SavedMovieRepository
) : ViewModel() {
    var savedMovies by mutableStateOf<List<MovieSaved>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun loadSavedMovies() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try {
                savedMovies = savedMovieRepository.getSavedMovies()
            } catch (e: Exception) {
                errorMessage = "Error: ${e.localizedMessage}"
            } finally {
                isLoading = false
            }
        }
    }

    fun setWatched(imdbId: String, isWatched: Boolean) {
        viewModelScope.launch {
            errorMessage = null

            try {
                savedMovieRepository.updateWatchedState(imdbId, isWatched)
                savedMovies = savedMovies.map {
                    if (it.id == imdbId) it.copy(isWatched = isWatched) else it
                }
            } catch (e: Exception) {
                errorMessage = "No se pudo actualizar: ${e.localizedMessage}"
            }
        }
    }

    fun setRating(imdbId: String, rating: Double) {
        val movie = savedMovies.firstOrNull { it.id == imdbId }

        if (movie == null || !movie.isWatched) {
            errorMessage = "Solo puedes calificar una película marcada como vista"
            return
        }

        viewModelScope.launch {
            errorMessage = null

            try {
                val updated = savedMovieRepository.updateRating(imdbId, rating)

                if (updated) {
                    savedMovies = savedMovies.map {
                        if (it.id == imdbId) it.copy(userRating = rating) else it
                    }
                }
            } catch (e: Exception) {
                errorMessage = "No se pudo calificar: ${e.localizedMessage}"
            }
        }
    }

    fun removeMovie(imdbId: String) {
        viewModelScope.launch {
            errorMessage = null

            try {
                val deleted = savedMovieRepository.deleteMovie(imdbId)

                if (deleted) {
                    savedMovies = savedMovies.filterNot { it.id == imdbId }
                }
            } catch (e: Exception) {
                errorMessage = "No se pudo quitar: ${e.localizedMessage}"
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val application = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                    ?: error("Application no disponible")

                val database = MovieDatabase.getInstance(application)

                LibraryViewModel(
                    savedMovieRepository = SavedMovieRepository(
                        movieSavedDao = database.movieSavedDao()
                    )
                )
            }
        }
    }
}
