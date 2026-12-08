package com.example.cinelist.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.cinelist.R
import com.example.cinelist.data.local.MovieSaved
import com.example.cinelist.data.remote.MovieDetailResponse
import com.example.cinelist.ui.theme.HighlightYellow
import com.example.cinelist.ui.theme.LightGrayCard
import com.example.cinelist.ui.theme.OnHighlight

@Composable
fun DetailMovie(
    movie: MovieDetailResponse?,
    isLoading: Boolean,
    errorMessage: String?,
    savedMovie: MovieSaved?,
    isSaving: Boolean,
    savedMovieError: String?,
    onBack: () -> Unit,
    onRetry: () -> Unit,
    onSave: () -> Unit,
    onWatchedChange: (Boolean) -> Unit,
    onRatingChange: (Double) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Button(onClick = onBack) {
                Text("Volver")
            }

            Button(onClick = onSave, enabled = movie != null && savedMovie == null && !isSaving) {
                Text(
                    when {
                        isSaving -> "Guardando..."
                        savedMovie != null -> "Guardado"
                        else -> "Guardar"
                    }
                )
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            when {
                isLoading -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        CircularProgressIndicator()
                        Text(
                            text = "Cargando detalle...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 12.dp)
                        )
                    }
                }

                errorMessage != null -> {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.errorContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = errorMessage,
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )
                            Button(onClick = onRetry) {
                                Text("Reintentar")
                            }
                        }
                    }
                }

                movie != null -> {
                    val infoColor = MaterialTheme.colorScheme.onSurfaceVariant

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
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
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                AsyncImage(
                                    model = movie.Poster,
                                    contentDescription = movie.Title,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .width(110.dp)
                                        .aspectRatio(2f / 3f)
                                        .clip(RoundedCornerShape(12.dp)),
                                    error = painterResource(R.drawable.image_error),
                                    fallback = painterResource(R.drawable.image_error)
                                )

                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = movie.Title,
                                        style = MaterialTheme.typography.headlineSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "${movie.Year} · ${movie.Type}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = infoColor
                                    )

                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        movie.Rated?.takeIf { it.isNotBlank() }?.let {
                                            InfoChip(it)
                                        }
                                        movie.Runtime?.takeIf { it.isNotBlank() }?.let {
                                            InfoChip(it)
                                        }
                                    }

                                    movie.imdbRating?.takeIf { it.isNotBlank() }?.let {
                                        InfoChip("★ $it IMDb")
                                    }
                                }
                            }
                        }

                        SectionCard(title = "Mi biblioteca") {
                            if (savedMovie == null) {
                                Text(
                                    text = "Guarda la película para poder marcarla como vista y calificarla.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = infoColor
                                )
                            } else {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Vista",
                                        style = MaterialTheme.typography.bodyLarge
                                    )
                                    Switch(
                                        checked = savedMovie.isWatched,
                                        onCheckedChange = onWatchedChange
                                    )
                                }

                                if (savedMovie.isWatched) {
                                    RatingSlider(
                                        rating = savedMovie.userRating,
                                        onRatingChange = onRatingChange
                                    )
                                } else {
                                    Text(
                                        text = "Marca la película como vista para poder calificarla.",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = infoColor
                                    )
                                }
                            }

                            savedMovieError?.let { message ->
                                Text(
                                    text = message,
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }

                        movie.Plot?.takeIf { it.isNotBlank() }?.let { plot ->
                            SectionCard(title = "Sinopsis") {
                                Text(
                                    text = plot,
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            }
                        }

                        SectionCard(title = "Reparto y equipo") {
                            DetailRow("Director", movie.Director)
                            DetailRow("Guionistas", movie.Writer)
                            DetailRow("Actores", movie.Actors)
                        }

                        SectionCard(title = "Detalles") {
                            DetailRow("Estreno", movie.Released)
                            DetailRow("Género", movie.Genre)
                            DetailRow("Idioma", movie.Language)
                            DetailRow("País", movie.Country)
                            DetailRow("Premios", movie.Awards)
                        }
                    }
                }
            }
        }
    }
}


@Composable
private fun SectionCard(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = LightGrayCard
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
            content()
        }
    }
}

@Composable
private fun InfoChip(text: String) {
    Surface(
        shape = RoundedCornerShape(50),
        color = HighlightYellow
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = OnHighlight,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun DetailRow(label: String, value: String?) {
    if (!value.isNullOrBlank()) {
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
