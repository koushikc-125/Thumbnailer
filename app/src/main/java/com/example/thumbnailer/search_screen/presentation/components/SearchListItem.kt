@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package com.example.thumnailerp.yt.presentation.home.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.thumbnailer.core.presentation.designsystem.components.SimpleFilledTonalIconButton
import com.example.thumbnailer.core.presentation.designsystem.components.ThemePreview
import com.example.thumbnailer.core.presentation.designsystem.icon.ApplicationIcon
import com.example.thumbnailer.core.presentation.designsystem.theme.ThumbnailerTheme
import com.example.thumbnailer.search_screen.domain.model.SearchResult

@Composable
fun SearchListItem(
    searchResultItem: SearchResult,
    onItemClick: () -> Unit,
    showRecent: Boolean = false,
    onClearClick: () -> Unit,
) {

    Box(
        modifier = Modifier.clickable { onItemClick() }
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
                .height(IntrinsicSize.Min),
            verticalAlignment = Alignment.CenterVertically
        ) {

            AsyncImage(
                model = searchResultItem.profileUrl,
                contentDescription = searchResultItem.title,
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop,
            )

            Spacer(Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = searchResultItem.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )/*                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = searchResultItem.title,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )*/
            }
            if (showRecent) {
                SimpleFilledTonalIconButton(
                    onClick = { onClearClick() },
                    icon = ApplicationIcon.Clear
                )
            }
        }
    }
}

@ThemePreview
@Composable
private fun SearchListItemPreview() {
    val item = SearchResult(
        itemId = "123456",
        title = "Hitesh Choudhary",
        profileUrl = "https://yt3.ggpht.com/arHIKjc6JTqF_b4QJKPHhQC_Jr8q0XfI7LEpJ0-VuiI0ZRz9xFNz94TWl4CLOcozLx-iAhV_=s800-c-k-c0x00ffffff-no-rj",
    )
    ThumbnailerTheme {
        SearchListItem(searchResultItem = item, onItemClick = {}, onClearClick = {})
    }
}
