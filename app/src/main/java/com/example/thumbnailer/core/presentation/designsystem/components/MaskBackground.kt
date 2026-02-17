package com.example.thumbnailer.core.presentation.designsystem.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

object MaskBackground {
    @Composable
    fun maskGradient(): Brush {
        val backgroundColor = MaterialTheme.colorScheme.background
        val gradientColors = listOf(
            backgroundColor, Color.Transparent
        )
        return remember(backgroundColor) {
            Brush.verticalGradient(gradientColors)
        }
    }
}

