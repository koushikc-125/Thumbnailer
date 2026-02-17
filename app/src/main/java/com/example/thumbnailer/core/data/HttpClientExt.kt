package com.example.thumbnailer.core.data

import com.example.thumbnailer.core.domain.DataError
import io.ktor.client.call.NoTransformationFoundException
import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse
import kotlinx.coroutines.ensureActive
import java.net.SocketTimeoutException
import java.nio.channels.UnresolvedAddressException
import kotlin.coroutines.coroutineContext

suspend inline fun <reified T> safeCall(
    execute: () -> HttpResponse,
): com.example.thumbnailer.core.domain.Result<T, DataError.Remote> {
    val response = try {
        execute()
    } catch (e: SocketTimeoutException) {
        return com.example.thumbnailer.core.domain.Result.Error(DataError.Remote.REQUEST_TIMEOUT)
    } catch (e: UnresolvedAddressException) {
        return com.example.thumbnailer.core.domain.Result.Error(DataError.Remote.NO_INTERNET)
    } catch (e: Exception) {
        coroutineContext.ensureActive()
        return com.example.thumbnailer.core.domain.Result.Error(DataError.Remote.UNKNOWN)
    }

    return responseToResult(response)
}

suspend inline fun <reified T> responseToResult(
    response: HttpResponse,
): com.example.thumbnailer.core.domain.Result<T, DataError.Remote> {
    return when (response.status.value) {
        in 200..299 -> {
            try {
                com.example.thumbnailer.core.domain.Result.Success(response.body<T>())
            } catch (e: NoTransformationFoundException) {
                com.example.thumbnailer.core.domain.Result.Error(DataError.Remote.SERIALIZATION)
            }
        }

        408 -> com.example.thumbnailer.core.domain.Result.Error(DataError.Remote.REQUEST_TIMEOUT)
        429 -> com.example.thumbnailer.core.domain.Result.Error(DataError.Remote.TOO_MANY_REQUESTS)
        in 500..599 -> com.example.thumbnailer.core.domain.Result.Error(DataError.Remote.SERVER)
        else -> com.example.thumbnailer.core.domain.Result.Error(DataError.Remote.UNKNOWN)
    }
}