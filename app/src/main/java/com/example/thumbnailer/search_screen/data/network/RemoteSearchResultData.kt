package com.example.thumbnailer.search_screen.data.network

import com.example.thumbnailer.core.domain.DataError
import com.example.thumbnailer.core.domain.Result
import com.example.thumbnailer.search_screen.data.dto.SearchResultDto

interface RemoteSearchResultData {
    suspend fun searchChannel(
        q: String,
        pageToken: String? = null
    ): Result<SearchResultDto, DataError.Remote>
}
