package com.example.cinelist.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.example.cinelist.R
import com.example.cinelist.components.RatingSlider
import com.example.cinelist.data.local.MovieSaved
import com.example.cinelist.ui.theme.LightGrayCard
import com.example.cinelist.ui.viewModel.LibraryViewModel

@Composable
fun LibraryScreen(
    viewModel: LibraryViewModel = viewModel(factory = LibraryViewModel.Factory)
) {
    LaunchedEffect(Unit) {
        viewModel.loadSavedMovies()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "My library",
            style = MaterialTheme.typography.headlineLarge,
        )

        when {
            viewModel.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            viewModel.errorMessage != null -> {
                Text(
                    text = viewModel.errorMessage!!,
                    color = MaterialTheme.colorScheme.error
                )
            }

            viewModel.savedMovies.isEmpty() -> {
                Text(
                    text = "No tienes películas guardadas",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(viewModel.savedMovies, key = { it.id }) { movie ->
                        SavedMovieCard(
                            movie = movie,
                            onWatchedChange = { viewModel.setWatched(movie.id, it) },
                            onRatingChange = { viewModel.setRating(movie.id, it) },
                            onRemove = { viewModel.removeMovie(movie.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SavedMovieCard(
    movie: MovieSaved,
    onWatchedChange: (Boolean) -> Unit,
    onRatingChange: (Double) -> Unit,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = LightGrayCard
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AsyncImage(
                model = movie.poster,
                contentDescription = movie.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .width(70.dp)
                    .aspectRatio(2f / 3f)
                    .clip(RoundedCornerShape(8.dp)),
                error = painterResource(R.drawable.image_error),
                fallback = painterResource(R.drawable.image_error)
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = movie.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${movie.year} · ${movie.type}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        when{
                            movie.isWatched -> "vista"
                            else -> "por ver"
                        },
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Switch(
                        checked = movie.isWatched,
                        onCheckedChange = onWatchedChange
                    )
                }

                if (movie.isWatched) {
                    RatingSlider(
                        rating = movie.userRating,
                        onRatingChange = onRatingChange
                    )
                } else {
                    Text(
                        text = "Marca la película como vista para poder calificarla.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                TextButton(
                    onClick = onRemove,
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text(
                        text = "Quitar de guardados",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}
