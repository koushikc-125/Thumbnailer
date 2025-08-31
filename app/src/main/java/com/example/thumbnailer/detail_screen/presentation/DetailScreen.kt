package com.example.thumbnailer.detail_screen.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel

@Composable
fun DetailScreenRoot(
    viewModel: DetailScreenViewModel = koinViewModel(),
    onBackPress: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    DetailScreen(state = state)

}

@Composable
private fun DetailScreen(
    state: DetailScreenUiState
) {

}
