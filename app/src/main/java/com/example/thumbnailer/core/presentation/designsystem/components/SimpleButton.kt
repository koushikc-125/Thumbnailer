package com.example.thumbnailer.core.presentation.designsystem.components

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.thumbnailer.core.presentation.designsystem.icon.ApplicationIcon

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun SimpleButton(
    onBack: () -> Unit,
    icon: ImageVector = ApplicationIcon.Back,
    resourceIcon: Int? = null
) {
    FilledTonalIconButton(
        onClick = onBack,
        colors = IconButtonColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f),
            disabledContainerColor = Color.Red,
            contentColor = MaterialTheme.colorScheme.primary.copy(.6f),
            disabledContentColor = Color.Red
        ),
        shapes = IconButtonShapes(
            shape = CircleShape,
            pressedShape = RoundedCornerShape(10.dp)
        )
    ) {
        if (resourceIcon != null) {
            Icon(painterResource(resourceIcon), "FilledTonalButtonIcon")
        } else {
            Icon(icon, "FilledTonalButtonIcon")
        }
    }
}