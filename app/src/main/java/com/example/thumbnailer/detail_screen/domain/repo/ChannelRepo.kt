package com.example.thumbnailer.detail_screen.domain.repo

import com.example.thumbnailer.core.domain.DataError
import com.example.thumbnailer.core.domain.PaginatedData
import com.example.thumbnailer.core.domain.Result
import com.example.thumbnailer.detail_screen.domain.model.Channel
import com.example.thumbnailer.detail_screen.domain.model.Thumbnail

interface ChannelRepo {
    suspend fun getChannelDetails(channelId: String): Result<Channel, DataError.Remote>
    suspend fun getThumbnail(playListId: String, pageToken: String? = null): Result<PaginatedData<Thumbnail>, DataError.Remote>
}