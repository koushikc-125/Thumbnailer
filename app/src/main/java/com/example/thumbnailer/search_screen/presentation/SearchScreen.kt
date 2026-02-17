@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)

package com.example.thumbnailer.search_screen.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.thumbnailer.core.presentation.designsystem.components.MaskBackground
import com.example.thumbnailer.core.presentation.designsystem.components.SimpleIconButton
import com.example.thumbnailer.core.presentation.designsystem.components.ThemePreview
import com.example.thumbnailer.core.presentation.designsystem.icon.ApplicationIcon
import com.example.thumbnailer.core.presentation.designsystem.theme.ThumbnailerTheme
import com.example.thumbnailer.search_screen.domain.model.SearchResult
import com.example.thumbnailer.search_screen.presentation.components.ItemSearchBar
import com.example.thumbnailer.search_screen.presentation.components.SearchList

@Composable
fun SearchScreenRoot(
    vm: SearchScreenViewModel,
    onBackClick: () -> Unit,
    onItemClick: (SearchResult) -> Unit,
    onClearItemClick: (String) -> Unit,
) {
    val state by vm.state.collectAsStateWithLifecycle()

    SearchScreen(
        state = state,
        onAction = { action ->
            when (action) {
                is SearchScreenAction.OnBackButtonClick -> {
                    onBackClick()
                }

                is SearchScreenAction.OnItemClick -> {
                    onItemClick(action.result)
                }

                is SearchScreenAction.OnClearItemClick -> {
                    onClearItemClick(action.itemId)
                }

                else -> Unit
            }
            vm.onAction(action)
        }
    )
}

@Composable
private fun SearchScreen(
    state: SearchScreenUiState,
    onAction: (SearchScreenAction) -> Unit,
) {
    val keyboardController = LocalSoftwareKeyboardController.current

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                ),
                modifier = Modifier.background(brush = MaskBackground.maskGradient()),
                navigationIcon = {
                    Spacer(Modifier.width(4.dp))
                    SimpleIconButton(
                        onClick = { onAction(SearchScreenAction.OnBackButtonClick) })
                },
                title = {
                    ItemSearchBar(
                        searchQuery = state.searchQuery, onSearchQueryChange = {
                            onAction(SearchScreenAction.OnSearchQueryChange(it))
                        }, onImeSearch = {
                            keyboardController?.hide()
                        }, modifier = Modifier
                            .height(52.dp)
                            .fillMaxWidth()
                    )
                },
                actions = {
                    SimpleIconButton(
                        onClick = { }, icon = ApplicationIcon.Option
                    )
                    Spacer(Modifier.width(4.dp))
                }
            )
        }
    ) { paddingValues ->
        if (!state.searchQuery.isBlank() && state.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = paddingValues.calculateTopPadding()),
                contentAlignment = Alignment.TopCenter
            ) {
                LoadingIndicator()
            }
        } else if (state.showSearchHistory) {
            if (state.searchHistory.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = paddingValues.calculateTopPadding()),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No Search History")
                }
            } else {
                SearchList(
                    paddingValues = paddingValues,
                    result = state.searchHistory,
                    onItemClick = { onAction(SearchScreenAction.OnItemClick(it)) },
                    showRecentList = true,
                    onClearClick = { onAction(SearchScreenAction.OnClearItemClick(it)) }
                )
            }
        } else {
            if (state.searchResult.isEmpty() && !state.isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = paddingValues.calculateTopPadding()),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No results found")
                }
            } else {
                SearchList(
                    paddingValues = paddingValues,
                    result = state.searchResult,
                    onItemClick = { onAction(SearchScreenAction.OnItemClick(it)) }, {}
                )
            }
        }
    }
}

@ThemePreview
@Composable
private fun SearchScreePreview() {
    ThumbnailerTheme {
        val state = SearchScreenUiState()
        SearchScreen(state, {})
    }
}
