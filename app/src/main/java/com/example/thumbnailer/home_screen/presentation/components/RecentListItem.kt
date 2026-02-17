package com.example.thumbnailer.home_screen.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.SubcomposeAsyncImage
import com.example.thumbnailer.R
import com.example.thumbnailer.core.presentation.designsystem.icon.ApplicationIcon
import com.example.thumbnailer.search_screen.domain.model.SearchResult

@Composable
fun RecentListItem(
    result: SearchResult,
    onClick: () -> Unit,
    errorIcon: ApplicationIcon = ApplicationIcon.Warning,
    ) {
    Box{
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SubcomposeAsyncImage(
                model = result.profileUrl,
                contentDescription = result.profileUrl,
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop,
                error = {
                    when {
                        LocalInspectionMode.current -> {
                            Image(
                                painter = painterResource(R.drawable.channels4_profile),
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
            Spacer(Modifier.height(8.dp))
            Text(
                result.title,
                style = MaterialTheme.typography.labelMedium
                )
        }
    }
}
