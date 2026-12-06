package com.example.cinelist.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun RatingSlider(
    rating: Double?,
    onRatingChange: (Double) -> Unit,
    modifier: Modifier = Modifier
) {
    var sliderValue by remember(rating) {
        mutableFloatStateOf((rating ?: 1.0).toFloat())
    }

    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = rating?.let { "Calificación: ${"%.1f".format(it)} / 5" }
                ?: "Sin calificar",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Slider(
            value = sliderValue,
            onValueChange = { sliderValue = it },
            onValueChangeFinished = { onRatingChange(sliderValue.toDouble()) },
            valueRange = 1f..5f,
            steps = 7
        )
    }
}
