package com.example.thumbnailer.search_screen.data.network

import com.example.thumbnailer.BuildConfig
import com.example.thumbnailer.core.data.safeCall
import com.example.thumbnailer.core.domain.DataError
import com.example.thumbnailer.core.domain.Result
import com.example.thumbnailer.search_screen.data.dto.SearchResultDto
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class KtorRemoteSearchResultData(
    private val client: HttpClient,
) : RemoteSearchResultData {
    override suspend fun searchChannel(
        q: String,
        pageToken: String?
    ): Result<SearchResultDto, DataError.Remote> {
        return safeCall<SearchResultDto> {
            client.get(
                urlString = NetworkRoute.SEARCH_URL
            ) {
                parameter("key", BuildConfig.YT_API_KEY)
                parameter("q", q)
                pageToken?.let { parameter("pageToken", it) }
            }
        }
    }
}