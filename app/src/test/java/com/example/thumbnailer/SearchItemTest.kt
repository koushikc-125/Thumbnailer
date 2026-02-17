package com.example.thumbnailer

import com.example.thumbnailer.core.domain.onError
import com.example.thumbnailer.core.domain.onSuccess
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

class SearchItemTest {
    @Test
    fun testSearchResultRepo() = runTest {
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

        val dataSource = KtorRemoteSearchResultData(httpClient)

        val res = dataSource.searchChannel("Hitesh Choudhary")

        res.onSuccess { data ->
            println("Success -> Total items: ${data.item.size}")
            println("Raw response: $data")

        }
        res.onError { err ->
            println("Error -> $err")
        }
    }
}