package com.example.thumbnailer.core.data

import com.example.thumbnailer.core.domain.DataError
import com.example.thumbnailer.core.domain.PaginatedData
import com.example.thumbnailer.core.domain.Paginator

class DefaultPaginator<Key, Item>(
    private val initialKey: Key,
    private val onLoadUpdated: (Boolean) -> Unit,
    private val onRequest: suspend (nextKey: Key) -> com.example.thumbnailer.core.domain.Result<PaginatedData<Item>, DataError.Remote>,
    private val getNextKey: (PaginatedData<Item>) -> Key,
    private val onError: suspend (DataError.Remote) -> Unit,
    private val onSuccess: suspend (items: List<Item>, newKey: Key) -> Unit,
) : Paginator<Key, Item> {

    private var currentKey = initialKey
    private var isMakingRequest = false

    override suspend fun loadNextItems() {
        if (isMakingRequest) {
            return
        }
        isMakingRequest = true
        onLoadUpdated(true)
        val result = onRequest(currentKey)
        isMakingRequest = false

        when (result) {
            is com.example.thumbnailer.core.domain.Result.Success -> {
                val paginatedData = result.data
                currentKey = getNextKey(paginatedData)
                onSuccess(paginatedData.items, currentKey)
            }

            is com.example.thumbnailer.core.domain.Result.Error -> {
                onError(result.error)
            }
        }
        onLoadUpdated(false)
    }

    override fun reset() {
        currentKey = initialKey
    }
}