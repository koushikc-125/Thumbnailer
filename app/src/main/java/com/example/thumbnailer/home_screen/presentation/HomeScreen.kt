@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.thumbnailer.home_screen.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.thumbnailer.core.presentation.designsystem.components.SimpleButton
import com.example.thumbnailer.core.presentation.designsystem.components.SimpleElevatedCard
import com.example.thumbnailer.core.presentation.designsystem.components.ThemePreview
import com.example.thumbnailer.core.presentation.designsystem.icon.ApplicationIcon
import com.example.thumbnailer.core.presentation.designsystem.theme.ThumbnailerTheme
import com.example.thumnailerp.yt.presentation.home.components.EmptyHomeScreen
import kotlinx.collections.immutable.toImmutableList
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreenRoot(
    viewModel: HomeScreenViewModel = koinViewModel(),
    onSearchButtonClick: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    HomeScreen(
        state = state,
        onAction = { action ->
            when (action) {
                is HomeScreenAction.OnSearchButtonClick -> onSearchButtonClick()
                else -> Unit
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
    val backgroundColor = MaterialTheme.colorScheme.background
    val gradientColors = listOf(
        backgroundColor,
        Color.Transparent
    ).toImmutableList()

    val gradientBrush = remember(gradientColors) {
        Brush.verticalGradient(colors = gradientColors)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                ),
                modifier = Modifier
                    .background(brush = gradientBrush),
                title = {
                    Text("Thumbnailer", style = MaterialTheme.typography.headlineMedium)
                },
                actions = {
                    SimpleButton(
                        { onAction(HomeScreenAction.OnSearchButtonClick) },
                        ApplicationIcon.Search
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
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp),
                    contentPadding = PaddingValues(
                        top = paddingValues.calculateTopPadding(),
                        bottom = paddingValues.calculateBottomPadding()
                    )
                ) {
                    items(10) {
                        SimpleElevatedCard(onClick = {}) {}
                        Spacer(Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}

@ThemePreview
@Composable
private fun HomeScreenPreview() {
    ThumbnailerTheme {
        val state = HomeScreenUiState(
            isLoading = true, error = null
        )
        HomeScreen(state, {})
    }
}
