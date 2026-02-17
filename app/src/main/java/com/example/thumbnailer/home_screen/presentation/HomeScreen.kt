@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.thumbnailer.home_screen.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.thumbnailer.core.presentation.designsystem.components.MaskBackground
import com.example.thumbnailer.core.presentation.designsystem.components.SimpleFilledTonalIconButton
import com.example.thumbnailer.core.presentation.designsystem.components.ThemePreview
import com.example.thumbnailer.core.presentation.designsystem.icon.ApplicationIcon
import com.example.thumbnailer.core.presentation.designsystem.theme.ThumbnailerTheme
import com.example.thumbnailer.home_screen.presentation.components.RecentList
import com.example.thumbnailer.search_screen.domain.model.SearchResult
import com.example.thumnailerp.yt.presentation.home.components.EmptyHomeScreen
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreenRoot(
    viewModel: HomeScreenViewModel = koinViewModel(),
    onItemClick: (SearchResult) -> Unit,
    onSearchButtonClick: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    HomeScreen(
        state = state,
        onAction = { action ->
            when (action) {
                is HomeScreenAction.OnSearchButtonClick -> {
                    onSearchButtonClick()
                }

                is HomeScreenAction.OnRecentItemClick -> {
                    onItemClick(action.result)
                }
            }
            viewModel.onAction(action)
        }
    )

}

@Composable
fun HomeScreen(
    state: HomeScreenUiState,
    onAction: (HomeScreenAction) -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                ),
                modifier = Modifier
                    .background(brush = MaskBackground.maskGradient()),
                title = {
                    Text("Thumbnailer", style = MaterialTheme.typography.headlineMedium)
                },
                actions = {
                    SimpleFilledTonalIconButton(
                        onClick = { onAction(HomeScreenAction.OnSearchButtonClick) },
                        icon = ApplicationIcon.Search
                    )
                    Spacer(Modifier.width(4.dp))
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            if (state.recentItem.isEmpty()) {
                EmptyHomeScreen()
            } else {
                RecentList(
                    paddingValues = paddingValues,
                    result = state.recentItem,
                    onItemClick = {}
                )
            }
        }
    }
}

@ThemePreview
@Composable
private fun HomeScreenPreview() {
    ThumbnailerTheme {
        val state = HomeScreenUiState(
            recentItem = listOf(
                SearchResult(
                    itemId = "1",
                    title = "Hitesh Choudhary",
                    profileUrl = ""
                ),
                SearchResult(
                    itemId = "2",
                    title = "Hitesh Choudhary",
                    profileUrl = ""
                ),
                SearchResult(
                    itemId = "3",
                    title = "Hitesh Choudhary",
                    profileUrl = ""
                ),
                SearchResult(
                    itemId = "4",
                    title = "Hitesh Choudhary",
                    profileUrl = ""
                ),
                SearchResult(
                    itemId = "5",
                    title = "Hitesh Choudhary",
                    profileUrl = ""
                ),
                SearchResult(
                    itemId = "6",
                    title = "Hitesh Choudhary",
                    profileUrl = ""
                ),
                SearchResult(
                    itemId = "7",
                    title = "Hitesh Choudhary",
                    profileUrl = ""
                ),
                SearchResult(
                    itemId = "8",
                    title = "Hitesh Choudhary",
                    profileUrl = ""
                ),
                SearchResult(
                    itemId = "9",
                    title = "Hitesh Choudhary",
                    profileUrl = ""
                ),
                SearchResult(
                    itemId = "10",
                    title = "Hitesh Choudhary",
                    profileUrl = ""
                ),
                SearchResult(
                    itemId = "11",
                    title = "Hitesh Choudhary",
                    profileUrl = ""
                ),

                ),
            isLoading = true, error = null
        )
        HomeScreen(state, {})
    }
}
