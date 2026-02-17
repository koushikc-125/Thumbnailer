package com.example.thumbnailer.core.presentation.designsystem.components

import androidx.compose.foundation.Image
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import coil3.compose.SubcomposeAsyncImage
import com.example.thumbnailer.core.presentation.designsystem.icon.ApplicationIcon

@Composable
fun SimpleAsyncImage(
    modifier: Modifier = Modifier,
    model: Any? = null,
    contentDescription: String? = null,
    inspectionModeImg: Painter,
    errorIcon: ApplicationIcon = ApplicationIcon.Warning,
) {
    SubcomposeAsyncImage(
        model = model,
        contentDescription = contentDescription,
        modifier = modifier,
        contentScale = ContentScale.Crop,
        error = {
            when {
                LocalInspectionMode.current -> {
                    Image(
                        painter = inspectionModeImg,
                        contentDescription = "demoImage"
                    )
                }
                else -> {
                    when(errorIcon) {
                        is ApplicationIcon.VectorIcon -> {
                            Icon(
                                imageVector = errorIcon.icon,
                                contentDescription = "Warning",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                        is ApplicationIcon.ResourceIcon -> {
                            Icon(
                                painter = painterResource(errorIcon.resId),
                                contentDescription = "Warning",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }
    )
}