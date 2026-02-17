package com.example.thumbnailer.detail_screen.data.network

import com.example.thumbnailer.core.domain.DataError
import com.example.thumbnailer.core.domain.Result
import com.example.thumbnailer.detail_screen.data.dto.channel.ChannelDto
import com.example.thumbnailer.detail_screen.data.dto.video.VideoThumbnailDto

interface RemoteChannelDetailData {
    suspend fun getChannelDetail(channelId: String): Result<ChannelDto, DataError.Remote>
    suspend fun getThumbnail(playlistId: String, pageToken: String? = null): Result<VideoThumbnailDto, DataError.Remote> // Modified
}