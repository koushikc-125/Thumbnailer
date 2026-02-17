package com.example.thumbnailer.detail_screen.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.thumbnailer.app.Route
import com.example.thumbnailer.core.data.DefaultPaginator
import com.example.thumbnailer.core.domain.Paginator
import com.example.thumbnailer.core.domain.onSuccess
import com.example.thumbnailer.detail_screen.domain.model.Channel
import com.example.thumbnailer.detail_screen.domain.model.Thumbnail
import com.example.thumbnailer.detail_screen.domain.repo.ChannelRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DetailScreenViewModel(
    private val repo: ChannelRepo,
    private val savedStateHandle: SavedStateHandle,
) : ViewModel() {
    private lateinit var videosPaginator: Paginator<String?, Thumbnail>
    private lateinit var shortsPaginator: Paginator<String?, Thumbnail>
    private val channelId = savedStateHandle.toRoute<Route.DetailScreen>().id
    private val _state = MutableStateFlow(DetailScreenUiState())

    val state = _state.onStart {
        setupPaginators()
        fetchChannelDetails()
        loadInitialThumbnails()
    }.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000L), _state.value
    )

    fun onAction(action: DetailScreenAction) {
        when (action) {
            is DetailScreenAction.OnSelectedBookChange -> {
                _state.update {
                    it.copy(
                        channel = Channel(
                            id = action.item.itemId,
                            title = action.item.title,
                            profileUrl = action.item.profileUrl
                        ), isLoading = false
                    )
                }
                fetchChannelDetails()
            }

            is DetailScreenAction.OnTabSelected -> {
                _state.update {
                    it.copy(
                        selectedTab = action.index
                    )
                }
            }

            is DetailScreenAction.OnMoreVideos -> {
                viewModelScope.launch {
                    videosPaginator.loadNextItems()
                }
            }

            is DetailScreenAction.OnMoreShorts -> {
                viewModelScope.launch {
                    shortsPaginator.loadNextItems()
                }
            }

            else -> {}
        }
    }

    private fun fetchChannelDetails() {
        _state.update {
            it.copy(
                isLoading = true
            )
        }
        viewModelScope.launch {
            repo.getChannelDetails(channelId).onSuccess { result ->
                _state.update { currentState ->
                    currentState.copy(
                        channel = result.copy(
                            // Preserve the image from shared data if it's the same
                            profileUrl = currentState.channel?.profileUrl ?: result.profileUrl
                        ), isLoading = false
                    )
                }
            }
        }
    }

    private fun setupPaginators() {
        videosPaginator = DefaultPaginator(
            initialKey = null,
            onLoadUpdated = { isLoading ->
                _state.update { currentState ->
                    currentState.copy(
                        isLoadingMoreVideos = isLoading,
                        // Handle initial loading state
                        isLoading = if (currentState.videoList.isEmpty() && currentState.shortList.isEmpty()) isLoading else currentState.isLoading
                    )
                }
            },
            onRequest = { nextKey ->
                repo.getThumbnail(channelId.replace("UC", "UULF"), nextKey)
            },
            getNextKey = { paginatedData -> paginatedData.nextPageToken },
            onError = { error ->
                _state.update { it.copy(error = "Failed to load more videos") }
            },
            onSuccess = { items, newKey ->
                _state.update { currentState ->
                    currentState.copy(
                        videoList = currentState.videoList + items,
                        canLoadMoreVideos = newKey != null
                    )
                }
            }
        )

        shortsPaginator = DefaultPaginator(
            initialKey = null,
            onLoadUpdated = { isLoading ->
                _state.update { it.copy(isLoadingMoreShorts = isLoading) }
            },
            onRequest = { nextKey ->
                repo.getThumbnail(channelId.replace("UC", "UUSH"), nextKey)
            },
            getNextKey = { paginatedData -> paginatedData.nextPageToken },
            onError = { error ->
                _state.update { it.copy(error = "Failed to load more shorts") }
            },
            onSuccess = { items, newKey ->
                _state.update { currentState ->
                    currentState.copy(
                        shortList = currentState.shortList + items,
                        canLoadMoreShorts = newKey != null
                    )
                }
            }
        )
    }

    private fun loadInitialThumbnails() {
        viewModelScope.launch {
            // Load first page of videos
            videosPaginator.reset()
            videosPaginator.loadNextItems()

            // Load first page of shorts
            shortsPaginator.reset()
            shortsPaginator.loadNextItems()
        }
    }
}