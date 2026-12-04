package com.example.cinelist.ui.viewModel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.cinelist.BuildConfig
import com.example.cinelist.data.remote.Movie
import com.example.cinelist.data.remote.MovieDetailResponse
import com.example.cinelist.data.remote.RetrofitInstance
import com.example.cinelist.data.repository.MovieRepository
import kotlinx.coroutines.launch

class MovieViewModel(
    private val repository: MovieRepository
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
        isDetailLoading = false
        detailErrorMessage = null
    }

    fun loadMovieDetail(imdbId: String) {
        selectedMovieId = imdbId
        movieDetail = null
        detailErrorMessage = null

        viewModelScope.launch {
            isDetailLoading = true

            try {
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

    companion object {
        val Factory = viewModelFactory {
            initializer {
                MovieViewModel(
                    repository = MovieRepository(
                        movieApi = RetrofitInstance.api,
                        apiKey = BuildConfig.OMDB_API_KEY
                    )
                )
            }
        }
    }
}
