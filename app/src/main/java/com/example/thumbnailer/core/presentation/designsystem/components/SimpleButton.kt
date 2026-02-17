package com.example.thumbnailer.core.presentation.designsystem.components

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.thumbnailer.core.presentation.designsystem.icon.ApplicationIcon

@Composable
fun SimpleIcon(
    icon: ApplicationIcon = ApplicationIcon.Back,
) {
    when (icon) {
        is ApplicationIcon.VectorIcon -> {
            Icon(imageVector = icon.icon, "icon")
        }

        is ApplicationIcon.ResourceIcon -> {
            Icon(painter = painterResource(icon.resId), "icon")
        }
    }
}

@Composable
fun SimpleIconButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    icon: ApplicationIcon = ApplicationIcon.Back,
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        when (icon) {
            is ApplicationIcon.VectorIcon -> {
                Icon(icon.icon, "IconButton")
            }

            is ApplicationIcon.ResourceIcon -> {
                Icon(painterResource(icon.resId), "IconButton")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun SimpleFilledTonalIconButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    icon: ApplicationIcon = ApplicationIcon.Back,
) {
    FilledTonalIconButton(
        onClick = onClick,
        modifier = modifier,
        colors = IconButtonColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            disabledContainerColor = Color.Red,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
            disabledContentColor = Color.Red
        ),
        shapes = IconButtonShapes(
            shape = CircleShape,
            pressedShape = RoundedCornerShape(10.dp)
        )
    ) {
        when (icon) {
            is ApplicationIcon.ResourceIcon -> {
                Icon(painterResource(icon.resId), "FilledTonalButtonIcon")
            }

            is ApplicationIcon.VectorIcon -> {
                Icon(icon.icon, "FilledTonalButtonIcon")
            }
        }
    }
}