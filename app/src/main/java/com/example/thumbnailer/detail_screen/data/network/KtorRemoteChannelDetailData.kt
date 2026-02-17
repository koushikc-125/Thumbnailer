package com.example.thumbnailer.detail_screen.data.network

import com.example.thumbnailer.core.data.safeCall
import com.example.thumbnailer.core.domain.DataError
import com.example.thumbnailer.core.domain.Result
import com.example.thumbnailer.detail_screen.data.dto.channel.ChannelDto
import com.example.thumbnailer.detail_screen.data.dto.video.VideoThumbnailDto
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class KtorRemoteChannelDetailData(
    private val client: HttpClient,
) : RemoteChannelDetailData {
    override suspend fun getChannelDetail(channelId: String): Result<ChannelDto, DataError.Remote> {
        return safeCall<ChannelDto> {
            client.get(
                urlString = NetworkRoute.CHANNEL_DETAIL
            ) {
                parameter("key", NetworkRoute.KEY)
                parameter("id", channelId)
                parameter("part","snippet,statistics,contentDetails,brandingSettings")
            }
        }
    }

    override suspend fun getThumbnail(playlistId: String, pageToken: String?): Result<VideoThumbnailDto, DataError.Remote> {
        return safeCall<VideoThumbnailDto> {
            client.get(
                urlString = NetworkRoute.VIDEO_THUMBNAIL
            ) {
                parameter("key", NetworkRoute.KEY)
                parameter("playlistId", playlistId)
                parameter("part", "snippet")
                pageToken?.let { parameter("pageToken", it) }
            }
        }
    }
}
