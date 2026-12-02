package com.example.cinelist.ui.viewModel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.cinelist.BuildConfig
import com.example.cinelist.data.remote.Movie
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
