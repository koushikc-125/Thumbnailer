package com.example.thumnailerp.yt.presentation.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.thumbnailer.core.presentation.designsystem.icon.ApplicationIcon

@Composable
fun EmptyHomeScreen(
    icon: ApplicationIcon = ApplicationIcon.Add,
    suggestion: Boolean = true,
    color: Color = MaterialTheme.colorScheme.primary,
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        when (icon) {
            is ApplicationIcon.ResourceIcon -> {
                Icon(
                    painter = painterResource(icon.resId),
                    contentDescription = "Empty Library",
                    modifier = Modifier
                        .size(128.dp)
                        .padding(16.dp),
                    tint = color
                )
            }

            is ApplicationIcon.VectorIcon -> {
                Icon(
                    imageVector = icon.icon,
                    contentDescription = "Empty Library",
                    modifier = Modifier
                        .size(128.dp)
                        .padding(16.dp),
                    tint = color
                )
            }

        }

        Text(
            text = "It's empty here",
            color = color
        )

        if (suggestion) {
            Text(
                text = "See the search icon above?",
                color = color
            )
        }
    }
}