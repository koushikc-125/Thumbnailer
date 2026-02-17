@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)

package com.example.thumbnailer.detail_screen.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.thumbnailer.core.presentation.designsystem.components.MaskBackground
import com.example.thumbnailer.core.presentation.designsystem.components.SimpleFilledTonalIconButton
import com.example.thumbnailer.core.presentation.designsystem.components.SimpleIcon
import com.example.thumbnailer.core.presentation.designsystem.components.ThemePreview
import com.example.thumbnailer.core.presentation.designsystem.icon.ApplicationIcon
import com.example.thumbnailer.core.presentation.designsystem.theme.ThumbnailerTheme
import com.example.thumbnailer.detail_screen.domain.model.Channel
import com.example.thumbnailer.detail_screen.domain.model.Thumbnail
import com.example.thumbnailer.detail_screen.presentation.components.DetailScreenContent
import com.example.thumbnailer.detail_screen.presentation.components.FullScreenImage
import com.example.thumbnailer.detail_screen.presentation.components.LongsThumbnailListItem
import com.example.thumbnailer.detail_screen.presentation.components.ShortsThumbnailListItem
import com.example.thumbnailer.detail_screen.presentation.components.SimpleBottomNavBar

@Composable
fun DetailScreenRoot(
    viewModel: DetailScreenViewModel,
    onBackPress: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    DetailScreen(
        state = state, onAction = { action ->
            when (action) {
                is DetailScreenAction.OnBackButtonClick -> {
                    onBackPress()
                }

                else -> {}
            }
            viewModel.onAction(action)
        }
    )
}

@Composable
private fun DetailScreen(
    state: DetailScreenUiState,
    onAction: (DetailScreenAction) -> Unit,
) {
    val items = listOf("Video", "Shorts")
    val selectedIcons = listOf(ApplicationIcon.VideoFill, ApplicationIcon.ShortsFill)
    val unselectedIcons = listOf(ApplicationIcon.Video, ApplicationIcon.Shorts)

    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier
                    .background(brush = MaskBackground.maskGradient()),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                ),
                navigationIcon = {
                    Spacer(Modifier.width(8.dp))
                    SimpleFilledTonalIconButton(
                        onClick = { onAction(DetailScreenAction.OnBackButtonClick) },
                        icon = ApplicationIcon.Back
                    )
                },
                title = {}
            )
        },
        bottomBar = {
            SimpleBottomNavBar(
                modifier = Modifier
                    .padding(vertical = 24.dp, horizontal = 94.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp)),
            ) {
                items.forEachIndexed { index, item ->
                    NavigationBarItem(
                        icon = {
                            SimpleIcon(
                                if (state.selectedTab == index) selectedIcons[index] else unselectedIcons[index]
                            )
                        },
                        selected = state.selectedTab == index,
                        onClick = { onAction(DetailScreenAction.OnTabSelected(index)) },
                    )
                }
            }
        }
    ) { paddingValues ->
        UnifiedThumbnailList(
            paddingValues = paddingValues,
            state = state,
            onItemClick = { },
            onAction = onAction
        )
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun UnifiedThumbnailList(
    paddingValues: PaddingValues,
    state: DetailScreenUiState,
    onItemClick: () -> Unit,
    onAction: (DetailScreenAction) -> Unit,
) {
    var activePhotoId by rememberSaveable { mutableStateOf<String?>(null) }
    val videoGridState = rememberLazyStaggeredGridState()
    val shortsGridState = rememberLazyStaggeredGridState()
    val girdState = if (state.selectedTab == 0) videoGridState else shortsGridState
    val (result, columns) = when (state.selectedTab) {
        0 -> state.videoList to StaggeredGridCells.Adaptive(200.dp)
        else -> state.shortList to StaggeredGridCells.Adaptive(180.dp)
    }

    LazyVerticalStaggeredGrid(
        columns = columns,
        state = girdState,
        verticalItemSpacing = 8.dp,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 8.dp),
    ) {
        item(span = StaggeredGridItemSpan.FullLine) {
            DetailScreenContent(state)
        }

        when {
            state.isLoading -> {
                item(span = StaggeredGridItemSpan.FullLine) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        LoadingIndicator()
                    }
                }
            }

            result.isEmpty() -> {
                item(span = StaggeredGridItemSpan.FullLine) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("No Video Found")
                    }
                }
            }

            else -> {
                items(
                    items = result,
                    key = { it.id }
                ) { thumbnail ->
                    if (state.selectedTab == 0) {
                        LongsThumbnailListItem(
                            thumbnail = thumbnail,
                            onClick = { activePhotoId = thumbnail.id }
                        )
                    } else {
                        ShortsThumbnailListItem(
                            thumbnail = thumbnail,
                            onClick = { activePhotoId = thumbnail.id }
                        )
                    }
                }

                // Pagination item - only show if more items can be loaded
                val canLoadMore = when (state.selectedTab) {
                    0 -> state.canLoadMoreVideos
                    else -> state.canLoadMoreShorts
                }

                if (canLoadMore) {
                    item(span = StaggeredGridItemSpan.FullLine) {
                        // Show loading indicator for pagination
                        if (state.isLoadingMoreVideos || state.isLoadingMoreShorts) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                LoadingIndicator()
                            }
                        }

                        // Trigger pagination when this item becomes visible
                        LaunchedEffect(Unit) {
                            when (state.selectedTab) {
                                0 -> if (state.canLoadMoreVideos && !state.isLoadingMoreVideos) {
                                    onAction(DetailScreenAction.OnMoreVideos)
                                }
                                1 -> if (state.canLoadMoreShorts && !state.isLoadingMoreShorts) {
                                    onAction(DetailScreenAction.OnMoreShorts)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    if (activePhotoId != null) {
        FullScreenImage(
            photo = result.first { it.id == activePhotoId },
            onDismiss = { activePhotoId = null },
            modifier = Modifier.fillMaxSize()
        )
    }
}

@ThemePreview
@Composable
private fun DetailScreenPreview() {
    ThumbnailerTheme {
        val videoThumbnailList = listOf(
            Thumbnail(
                id = "2",
                publishAt = "3",
                channelId = "55",
                title = "Hello",
                url = "44"
            )
        )
        val channel = Channel(
            id = "UCXgGY0wkgOzynnHvSEVmE3A",
            title = "Hitesh Choudhary",
            description = "Website: https://hiteshchoudhary.com\\nHey there everyone, Hitesh here back again with another video!\\nThis means I create a lot of videos, every single week. I cover a wide range of subjects like programming, what's latest in tech, new frameworks, open-source products etc. I keep my interest in a wide area of tech like Javascript, Python, PHP, Machine Learning, etc.\\n\\nFor the Business purpose, Sponsorships and invitation, reach out at team@hiteshchoudhary.com\\n\\nNOTE: Personal questions and code-related questions are not answered at this email. Post them in the course discussion section or react me out at social platforms.\\n\\n#iWriteCode\\n\\nInstagram: https://instagram.com/hiteshchoudharyofficial\\nFacebook: www.fb.com/HiteshChoudharyPage",
            handle = "@hiteshcodelab",
            publishedAt = "2011-10-24T10:25:16Z",
            profileUrl = "https://yt3.ggpht.com/arHIKjc6JTqF_b4QJKPHhQC_Jr8q0XfI7LEpJ0-VuiI0ZRz9xFNz94TWl4CLOcozLx-iAhV_=s800-c-k-c0x00ffffff-no-rj",
            country = "IN",
            viewCount = "73677915",
            subscriberCount = "1010000",
            videoCount = "1699",
            keywords = "Programming code hitesh python javascript devops cloud react FAANG MERN reactjs \\\"learn javascript\\\" \\\"javascript for beginners\\\"",
            bannerUrl = "https://yt3.googleusercontent.com/kemZJqQd_ZA3UUzyk5SaISkeWdY1zwcDTq0y2NQLBQEl6iHNWcJy3K-EMg2gE9W7bGNuIb9ahqI=w1707-fcrop64=1,00005a57ffffa5a8-k-c0xffffffff-no-nd-rj"
        )
        val state = DetailScreenUiState(
            videoList = videoThumbnailList,
            channel = channel,
            isLoading = false,
            error = null,
        )
        DetailScreen(state, {})
    }
}
