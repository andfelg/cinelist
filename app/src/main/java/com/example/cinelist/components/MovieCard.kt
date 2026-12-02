package com.example.cinelist.components

import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import coil3.compose.AsyncImage
import com.example.cinelist.R
import com.example.cinelist.data.remote.Movie

@Composable
fun MovieCard(movie: Movie) {
    Text(
        text = movie.Title,
        fontWeight = FontWeight.Bold
    )
    AsyncImage(
        model = movie.Poster,
        contentDescription = movie.Title,
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxWidth().fillMaxHeight(),
        error = painterResource(R.drawable.image_error),
        fallback = painterResource(R.drawable.image_error)
    )
    Text(text = "${movie.Year} · ${movie.Type}")
}