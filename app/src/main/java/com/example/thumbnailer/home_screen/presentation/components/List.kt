package com.example.thumbnailer.home_screen.presentation.components

import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.example.thumbnailer.search_screen.domain.model.SearchResult

@Composable
fun List(
    result: List<SearchResult>,
    onItemClick: (SearchResult) -> Unit
) {
    LazyRow(

    ) {
        items(
            items = result,
            key = { it.itemId }
        ) { result ->
            ListItem(
                result = result,
                onClick = { onItemClick(result) }
            )
        }
    }
}