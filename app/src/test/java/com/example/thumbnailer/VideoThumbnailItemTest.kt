package com.example.thumbnailer

import com.example.thumbnailer.core.domain.onError
import com.example.thumbnailer.core.domain.onSuccess
import com.example.thumbnailer.detail_screen.data.network.KtorRemoteChannelDetailData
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

class VideoThumbnailItemTest {
    @Test
    fun shortVideoThumbnailItemRepo() = runTest {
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

        val res = dataSource.getThumbnail("UUSHXgGY0wkgOzynnHvSEVmE3A")

        res.onSuccess { data ->
            println("Success for Shorts -> Total items: ${data.item.size}")
            println("Raw response: $data")

        }
        res.onError { err ->
            println("Error -> $err")
        }
    }

    @Test
    fun longVideoThumbnailItemRepo() = runTest {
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

        val res = dataSource.getThumbnail("UULFwrVwiJllwhJUKXKmjLcckQ")

        res.onSuccess { data ->
            println("Success for Videos -> Total items: ${data.item.size}\n")
            println("Raw response: ${data.nextPageToken}\n")

        }
        res.onError { err ->
            println("Error -> $err")
        }
    }
}