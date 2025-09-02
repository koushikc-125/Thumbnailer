package com.example.thumbnailer.search_screen.domain.repo

import com.example.thumbnailer.core.domain.DataError
import com.example.thumbnailer.core.domain.Result
import com.example.thumbnailer.search_screen.domain.model.SearchResult
import kotlinx.coroutines.flow.Flow
import kotlin.contracts.Returns

interface SearchResultRepo {
    fun getSearchHistory(): Flow<List<SearchResult>>
    suspend fun searchItems(query: String): Result<List<SearchResult>, DataError.Remote>
}