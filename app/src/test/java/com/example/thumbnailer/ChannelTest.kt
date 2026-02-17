package com.example.thumbnailer

import com.example.thumbnailer.core.domain.onError
import com.example.thumbnailer.core.domain.onSuccess
import com.example.thumbnailer.detail_screen.data.network.KtorRemoteChannelDetailData
import com.example.thumbnailer.search_screen.data.network.KtorRemoteSearchResultData
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import org.junit.Test

class ChannelTest {
    @Test
    fun testChannelRepo() = runTest {
        val httpClient = HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    prettyPrint = true
                })
            }
            // Add logging to see the actual HTTP request and response
            install(Logging) {
                logger = Logger.DEFAULT
                level = LogLevel.ALL
            }
        }

        val dataSource = KtorRemoteChannelDetailData(httpClient)
        val res = dataSource.getChannelDetail("UCXgGY0wkgOzynnHvSEVmE3A")
        res
            .onSuccess { data ->
                print("Success -> \n $data")
            }
            .onError { err ->
                print("Error -> \n ${err.ordinal}")
            }
    }
}