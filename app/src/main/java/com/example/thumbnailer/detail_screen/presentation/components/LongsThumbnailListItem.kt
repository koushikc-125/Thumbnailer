package com.example.thumbnailer.detail_screen.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import coil3.compose.AsyncImage
import com.example.thumbnailer.detail_screen.domain.model.Thumbnail

@Composable
fun LongsThumbnailListItem(
    thumbnail: Thumbnail,
    onClick: () -> Unit,
) {
    val backgroundColor = MaterialTheme.colorScheme.background
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(16f / 9f)
            .clickable { onClick() }
    ) {
        Box(
            Modifier
                .zIndex(1f)
                .fillMaxWidth()
                .fillMaxHeight(.28f)
                .align(Alignment.BottomCenter)
                .dropShadow(
                    shape = RoundedCornerShape(12.dp),
                    block = {
                        offset = Offset(0f,8f)
                        radius = 10f
                        brush = Brush.verticalGradient(
                            colors = listOf(Color.Transparent, backgroundColor)
                        )
                        blendMode = BlendMode.SrcOver
                    }
                )
        )
        AsyncImage(
            model = thumbnail.url,
            contentDescription = thumbnail.title,
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop,
        )
    }
}

@Preview
@Composable
private fun LongsThumbnailListItemPreview() {
    LongsThumbnailListItem(
        thumbnail = Thumbnail(
            id = "",
            publishAt = "",
            channelId = "",
            title = "",
            url = ""
        ), {}
    )
}
