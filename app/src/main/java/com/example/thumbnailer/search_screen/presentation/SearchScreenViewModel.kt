package com.example.thumbnailer.search_screen.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.thumbnailer.core.data.DefaultPaginator
import com.example.thumbnailer.core.domain.Paginator
import com.example.thumbnailer.search_screen.domain.model.SearchResult
import com.example.thumbnailer.search_screen.domain.repo.SearchResultRepo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SearchScreenViewModel(
    private val repo: SearchResultRepo,
) : ViewModel() {
    private var searchJob: Job? = null
    private var observeSearchHistoryJob: Job? = null
    private lateinit var searchResultPaginator: Paginator<String?, SearchResult>
    private var _state = MutableStateFlow(SearchScreenUiState())
    val state = _state
        .onStart {
            observeSearchHistory()
            observeSearchQuery()
        }
        .stateIn(
            viewModelScope,
            SharingStarted.Eagerly,
            _state.value
        )

    fun onAction(action: SearchScreenAction) {
        when (action) {
            is SearchScreenAction.OnClearItemClick -> {
                viewModelScope.launch {
                    repo
                        .deleteSearchHistory(action.itemId)
                }
            }

            is SearchScreenAction.OnSearchQueryChange -> {
                _state.update {
                    it.copy(searchQuery = action.q)
                }
            }

            is SearchScreenAction.OnItemClick -> {
                viewModelScope.launch {
                    repo
                        .addRecentItem(action.result)
                }
            }

            is SearchScreenAction.OnMoreVideos -> {
                viewModelScope.launch {
                    searchResultPaginator.loadNextItems()
                }
            }

            else -> {}
        }
    }

    private fun setupPaginator(q:String) {
        searchResultPaginator = DefaultPaginator(
            initialKey = null,
            onLoadUpdated = { isLoading ->
                _state.update { currentState ->
                    currentState.copy(
                        isLoadingMoreSearchResult = isLoading,
                        // Handle initial loading state
                        isLoading = if (currentState.searchResult.isEmpty()) isLoading else currentState.isLoading
                    )
                }
            },
            onRequest = { nextKey ->
                repo
                    .searchItems(
                        q,
                        nextKey
                    )
            },
            getNextKey = { paginatedData ->
                paginatedData
                    .nextPageToken
            },
            onError = { error ->
                _state.update {
                    it.copy(
                        error = "Failed to load more videos",
                        isLoading = false // Add this line
                    )
                }
            },
            onSuccess = { items, newKey ->
                _state.update { currentState ->
                    currentState.copy(
                        searchResult = if (currentState.searchResult.isEmpty()) {
                            items // First page
                        } else {
                            currentState.searchResult + items // Subsequent pages
                        },
                        canLoadMoreSearchResult = newKey != null,
                        isLoading = false, // Add this line
                        error = null
                    )
                }
            }
        )
    }

    private fun observeSearchHistory() {
        Log.d("SearchVM", "observeSearchHistory() called")
        observeSearchHistoryJob?.cancel()
        observeSearchHistoryJob = repo
            .getSearchHistory()
            .flowOn(Dispatchers.IO)
            .onEach { results ->
                Log.d("SearchVM", "Search history updated with ${results.size} items")
                _state.update {
                    it.copy(searchHistory = results)
                }
            }
            .launchIn(viewModelScope)
    }

    private fun observeSearchQuery() {
        _state
            .map { it.searchQuery }
            .distinctUntilChanged()
            .debounce(500L)
            .onEach { query ->
                when {
                    query.isEmpty() -> {
                        searchJob?.cancel()
                        _state.update {
                            it.copy(
                                error = null,
                                searchResult = emptyList(),
                                showSearchHistory = true
                            )
                        }
                    }

                    query.length >= 2 -> {
                        observeSearchHistoryJob?.cancel()
                        searchJob?.cancel()
                        searchJob = searchItem(query)
                        _state.update {
                            it.copy(showSearchHistory = false)
                        }
                    }

                    else -> {
                        searchJob?.cancel()
                        _state.update {
                            it.copy(
                                searchResult = emptyList(),
                                showSearchHistory = true
                            )
                        }
                    }
                }
            }
            .launchIn(viewModelScope)
    }

    private fun searchItem(q: String) = viewModelScope.launch {
        _state.update {
            it.copy(
                isLoading = true,
                searchResult = emptyList() // This clears previous results
            )
        }
        setupPaginator(q)
        searchResultPaginator.reset()
        searchResultPaginator.loadNextItems()
    }

}