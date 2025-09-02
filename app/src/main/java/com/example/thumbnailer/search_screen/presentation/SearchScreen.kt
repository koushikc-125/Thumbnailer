@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.thumbnailer.search_screen.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.thumbnailer.core.presentation.designsystem.components.SimpleButton
import com.example.thumbnailer.core.presentation.designsystem.components.ThemePreview
import com.example.thumbnailer.core.presentation.designsystem.icon.ApplicationIcon
import com.example.thumbnailer.core.presentation.designsystem.theme.ThumbnailerTheme
import org.koin.androidx.compose.koinViewModel

@Composable
fun SearchScreenRoot(
    vm: SearchScreenViewModel = koinViewModel(),
    onItemClick: () -> Unit,
    onBackPress: () -> Unit
) {
    val state by vm.state.collectAsStateWithLifecycle()
    SearchScreen(state, onBackPress)
}

@Composable
private fun SearchScreen(
    state: SearchScreenUiState,
    onBackPress: () -> Unit
) {
    Scaffold(
        modifier = Modifier
            .clip(RoundedCornerShape(18.dp)),
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    Spacer(Modifier.width(4.dp))
                    SimpleButton(onBackPress, ApplicationIcon.Back)
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = paddingValues.calculateBottomPadding())
        ) {
            Text("Search Screen")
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
