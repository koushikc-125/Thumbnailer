package com.example.thumbnailer.detail_screen.data.repo

import com.example.thumbnailer.core.domain.DataError
import com.example.thumbnailer.core.domain.PaginatedData
import com.example.thumbnailer.core.domain.Result
import com.example.thumbnailer.core.domain.map
import com.example.thumbnailer.detail_screen.data.mapper.toDomain
import com.example.thumbnailer.detail_screen.data.network.RemoteChannelDetailData
import com.example.thumbnailer.detail_screen.domain.model.Channel
import com.example.thumbnailer.detail_screen.domain.model.Thumbnail
import com.example.thumbnailer.detail_screen.domain.repo.ChannelRepo

class DefaultChannelDetailRepo(
    private val repo: RemoteChannelDetailData,
) : ChannelRepo {
    override suspend fun getChannelDetails(channelId: String): Result<Channel, DataError.Remote> {
        return repo
            .getChannelDetail(channelId).map { dto ->
                dto.item.first().toDomain()
            }
    }

    override suspend fun getThumbnail(
        playListId: String,
        pageToken: String?,
    ): Result<PaginatedData<Thumbnail>, DataError.Remote> {
        return repo
            .getThumbnail(playListId, pageToken).map { dto ->
                PaginatedData(
                    items = dto.item.map { it.toDomain() },
                    nextPageToken = dto.nextPageToken
                )
            }
    }

}