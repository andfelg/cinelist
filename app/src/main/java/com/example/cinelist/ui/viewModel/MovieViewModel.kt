package com.example.cinelist.ui.viewModel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.cinelist.BuildConfig
import com.example.cinelist.data.local.MovieDatabase
import com.example.cinelist.data.local.MovieSaved
import com.example.cinelist.data.remote.Movie
import com.example.cinelist.data.remote.MovieDetailResponse
import com.example.cinelist.data.remote.RetrofitInstance
import com.example.cinelist.data.repository.MovieRepository
import com.example.cinelist.data.repository.SavedMovieRepository
import kotlinx.coroutines.launch

class MovieViewModel(
    private val repository: MovieRepository,
    private val savedMovieRepository: SavedMovieRepository
) : ViewModel() {
    var movies by mutableStateOf<List<Movie>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var selectedMovieId by mutableStateOf<String?>(null)
        private set

    var movieDetail by mutableStateOf<MovieDetailResponse?>(null)
        private set

    var isDetailLoading by mutableStateOf(false)
        private set

    var detailErrorMessage by mutableStateOf<String?>(null)
        private set

    var savedMovie by mutableStateOf<MovieSaved?>(null)
        private set

    var isSavingMovie by mutableStateOf(false)
        private set

    var savedMovieError by mutableStateOf<String?>(null)
        private set

    fun searchMovies(query: String) {
        val cleanQuery = query.trim()

        if (cleanQuery.isEmpty()) {
            movies = emptyList()
            errorMessage = null
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try {
                movies = repository.searchMoviesByName(cleanQuery)

                if (movies.isEmpty()) {
                    errorMessage = "No se encontraron películas"
                }
            } catch (e: Exception) {
                movies = emptyList()
                errorMessage = "Error: ${e.localizedMessage}"
            } finally {
                isLoading = false
            }
        }
    }

    fun clearMovieDetail() {
        selectedMovieId = null
        movieDetail = null
        savedMovie = null
        savedMovieError = null
        isDetailLoading = false
        isSavingMovie = false
        detailErrorMessage = null
    }

    fun loadMovieDetail(imdbId: String) {
        selectedMovieId = imdbId
        movieDetail = null
        savedMovie = null
        savedMovieError = null
        detailErrorMessage = null

        viewModelScope.launch {
            isDetailLoading = true

            try {
                savedMovie = savedMovieRepository.getSavedMovie(imdbId)

                val detail = repository.getMovieDetail(imdbId)

                if (detail == null) {
                    detailErrorMessage = "No se pudo cargar el detalle de la película"
                } else {
                    movieDetail = detail
                }
            } catch (e: Exception) {
                detailErrorMessage = "Error: ${e.localizedMessage}"
            } finally {
                isDetailLoading = false
            }
        }
    }

    fun saveCurrentMovie() {
        val detail = movieDetail ?: return

        viewModelScope.launch {
            isSavingMovie = true
            savedMovieError = null

            try {
                savedMovieRepository.saveMovie(
                    MovieSaved(
                        id = detail.imdbID,
                        title = detail.Title,
                        year = detail.Year,
                        type = detail.Type,
                        poster = detail.Poster,
                        rated = detail.Rated,
                        released = detail.Released,
                        runtime = detail.Runtime,
                        genre = detail.Genre,
                        director = detail.Director,
                        writer = detail.Writer,
                        actors = detail.Actors,
                        plot = detail.Plot,
                        language = detail.Language,
                        country = detail.Country,
                        awards = detail.Awards,
                        imdbRating = detail.imdbRating
                    )
                )

                savedMovie = savedMovieRepository.getSavedMovie(detail.imdbID)
            } catch (e: Exception) {
                savedMovieError = "No se pudo guardar: ${e.localizedMessage}"
            } finally {
                isSavingMovie = false
            }
        }
    }

    fun refreshSavedMovie() {
        val imdbId = selectedMovieId ?: return

        viewModelScope.launch {
            try {
                savedMovie = savedMovieRepository.getSavedMovie(imdbId)
            } catch (_: Exception) {
            }
        }
    }

    fun setSavedMovieWatched(isWatched: Boolean) {
        val saved = savedMovie ?: return

        viewModelScope.launch {
            savedMovieError = null

            try {
                savedMovieRepository.updateWatchedState(saved.id, isWatched)
                savedMovie = saved.copy(isWatched = isWatched)
            } catch (e: Exception) {
                savedMovieError = "No se pudo actualizar: ${e.localizedMessage}"
            }
        }
    }

    fun setSavedMovieRating(rating: Double) {
        val saved = savedMovie ?: return

        if (!saved.isWatched) {
            savedMovieError = "Solo puedes calificar una película marcada como vista"
            return
        }

        viewModelScope.launch {
            savedMovieError = null

            try {
                val updated = savedMovieRepository.updateRating(saved.id, rating)

                if (updated) {
                    savedMovie = saved.copy(userRating = rating)
                } else {
                    savedMovieError = "La película no está guardada"
                }
            } catch (e: Exception) {
                savedMovieError = "No se pudo calificar: ${e.localizedMessage}"
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val application = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                    ?: error("Application no disponible")

                val database = MovieDatabase.getInstance(application)

                MovieViewModel(
                    repository = MovieRepository(
                        movieApi = RetrofitInstance.api,
                        apiKey = BuildConfig.OMDB_API_KEY
                    ),
                    savedMovieRepository = SavedMovieRepository(
                        movieSavedDao = database.movieSavedDao()
                    )
                )
            }
        }
    }
}
