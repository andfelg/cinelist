package com.example.cinelist.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cinelist.R
import com.example.cinelist.ui.viewModel.MovieViewModel
import coil3.compose.AsyncImage
import com.example.cinelist.components.MovieCard

@Composable
fun MovieScreen(
    viewModel: MovieViewModel = viewModel(factory = MovieViewModel.Factory)
) {
    var query by remember { mutableStateOf("") }

    val search = {
        if (query.isNotBlank() && !viewModel.isLoading) {
            viewModel.searchMovies(query)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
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
                Column {
                    MovieCard(movie)
                }
                HorizontalDivider()
            }
        }
    }
}
