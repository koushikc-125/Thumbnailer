package com.example.thumbnailer.search_screen.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.thumbnailer.search_screen.domain.model.SearchResult
import com.example.thumbnailer.search_screen.presentation.SearchScreenAction
import com.example.thumbnailer.search_screen.presentation.SearchScreenUiState
import com.example.thumnailerp.yt.presentation.home.components.SearchListItem

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun SearchList(
    paddingValues: PaddingValues,
    result: List<SearchResult>,
    onItemClick: (SearchResult) -> Unit,
    onClearClick: (String) -> Unit,
    showRecentList: Boolean = false,
    onAction: ((SearchScreenAction) -> Unit)? = null,
    state: SearchScreenUiState? = null,
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 8.dp),
        contentPadding = PaddingValues(
            top = paddingValues.calculateTopPadding(),
            bottom = paddingValues.calculateBottomPadding()
        )
    ) {
        item {
            if (showRecentList) {
                Spacer(Modifier.height(22.dp))
                Text("Recent Search")
            }
        }

        items(
            items = result,
            key = { it.itemId }
        ) { searchResult ->
            SearchListItem(
                searchResultItem = searchResult,
                onItemClick = { onItemClick(searchResult) },
                showRecent = showRecentList,
                onClearClick = { onClearClick(searchResult.itemId) }
            )
        }

        if (!showRecentList && result.isNotEmpty() && state != null) {
            if (state.canLoadMoreSearchResult) {
                item {
                    if (state.isLoadingMoreSearchResult) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            LoadingIndicator()
                        }
                    }

                    LaunchedEffect(Unit) {
                        if (state.canLoadMoreSearchResult && !state.isLoadingMoreSearchResult) {
                            onAction?.invoke(SearchScreenAction.OnMoreVideos)
                        }
                    }
                }
            }
        }
    }
}
