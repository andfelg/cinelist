package com.example.cinelist.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cinelist.components.DetailMovie
import com.example.cinelist.components.MovieCard
import com.example.cinelist.ui.viewModel.MovieViewModel

@Composable
fun MovieScreen(
    viewModel: MovieViewModel = viewModel(factory = MovieViewModel.Factory)
) {
    var query by remember { mutableStateOf("") }

    val selectedMovieId = viewModel.selectedMovieId

    LaunchedEffect(selectedMovieId) {
        if (selectedMovieId != null) {
            viewModel.refreshSavedMovie()
        }
    }

    BackHandler(enabled = selectedMovieId != null) {
        viewModel.clearMovieDetail()
    }

    if (selectedMovieId != null) {
        DetailMovie(
            movie = viewModel.movieDetail,
            isLoading = viewModel.isDetailLoading,
            errorMessage = viewModel.detailErrorMessage,
            savedMovie = viewModel.savedMovie,
            isSaving = viewModel.isSavingMovie,
            savedMovieError = viewModel.savedMovieError,
            onBack = viewModel::clearMovieDetail,
            onRetry = { viewModel.loadMovieDetail(selectedMovieId) },
            onSave = viewModel::saveCurrentMovie,
            onWatchedChange = viewModel::setSavedMovieWatched,
            onRatingChange = viewModel::setSavedMovieRating
        )
        return
    }

    val search = {
        if (query.isNotBlank() && !viewModel.isLoading) {
            viewModel.searchMovies(query)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text= "Welcome to Cinelist!",
            style = MaterialTheme.typography.headlineLarge,
        )

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("Nombre de la película") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { search() })
        )

        Button(
            onClick = search,
            enabled = query.isNotBlank() && !viewModel.isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Buscar")
        }

        if (viewModel.isLoading) {
            CircularProgressIndicator()
        }

        viewModel.errorMessage?.let { message ->
            Text(text = message)
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(viewModel.movies) { movie ->
                MovieCard(
                    movie = movie,
                    onClick = { viewModel.loadMovieDetail(movie.imdbID) }
                )
                HorizontalDivider()
            }
        }
    }
}
