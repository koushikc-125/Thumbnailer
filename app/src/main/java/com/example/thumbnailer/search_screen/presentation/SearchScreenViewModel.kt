package com.example.thumbnailer.search_screen.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.thumbnailer.core.domain.onError
import com.example.thumbnailer.core.domain.onSuccess
import com.example.thumbnailer.search_screen.domain.model.SearchResult
import com.example.thumbnailer.search_screen.domain.repo.SearchResultRepo
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SearchScreenViewModel(
    private val repo: SearchResultRepo
) : ViewModel() {

    private var cachedBooks = emptyList<SearchResult>()
    private var searchJob: Job? = null
    private var observeSearchHistoryJob: Job? = null
    private var _state = MutableStateFlow(SearchScreenUiState())
    val state = _state
        .onStart {
            if (cachedBooks.isEmpty()) {
                observeSearchQuery()
            }
            observeSearchHistory()
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _state.value
        )

    fun onAction(action: SearchScreenAction) {
        when (action) {
            is SearchScreenAction.OnBackClick -> {}
            is SearchScreenAction.OnSearchQueryChane -> {
                _state.update {
                    it.copy(searchQuery = action.q)
                }
            }
        }
    }

    private fun observeSearchHistory() {
        observeSearchHistoryJob?.cancel()
        observeSearchHistoryJob = repo
            .getSearchHistory()
            .onEach { results ->
                _state.update {
                    it.copy(searchHistory = results)
                }

            }
            .launchIn(viewModelScope)

    }

    private fun observeSearchQuery() {
        state
            .map { it.searchQuery }
            .distinctUntilChanged()
            .debounce(500L)
            .onEach { query ->
                when {
                    query.isEmpty() -> {
                        _state.update {
                            it.copy(
                                error = null,
                                searchResult = cachedBooks
                            )
                        }
                    }

                    query.length >= 2 -> {
                        searchJob?.cancel()
                        searchJob = searchItem(query)
                    }
                }
            }
            .launchIn(viewModelScope)
    }

    private fun searchItem(q: String) = viewModelScope.launch {
        _state.update {
            it.copy(
                isLoading = true
            )
        }
        repo
            .searchItems(q)
            .onSuccess { searchResult ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = null,
                        searchResult = searchResult
                    )
                }
            }
            .onError { error ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = error.name,
                        searchResult = emptyList()
                    )
                }
            }
    }

}