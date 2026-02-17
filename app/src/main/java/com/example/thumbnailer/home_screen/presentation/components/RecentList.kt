package com.example.thumbnailer.home_screen.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.thumbnailer.search_screen.domain.model.SearchResult

@Composable
fun RecentList(
    paddingValues: PaddingValues,
    result: List<SearchResult>,
    onItemClick: (SearchResult) -> Unit,
) {
    Column(
        modifier = Modifier
            .padding(top = paddingValues.calculateTopPadding())
    ) {
        Text(
            text = "Recent",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier
                .padding(start = 24.dp)
        )
        LazyRow(
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = result,
                key = { it.itemId }
            ) { result ->
                RecentListItem(
                    result = result,
                    onClick = { onItemClick(result) }
                )
            }
        }
    }
}