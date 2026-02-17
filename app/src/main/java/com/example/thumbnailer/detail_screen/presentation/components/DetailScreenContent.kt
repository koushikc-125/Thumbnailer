package com.example.thumbnailer.detail_screen.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.thumbnailer.R
import com.example.thumbnailer.core.presentation.designsystem.components.SimpleAsyncImage
import com.example.thumbnailer.detail_screen.presentation.DetailScreenUiState
import com.example.thumbnailer.detail_screen.util.toSub
import com.example.thumbnailer.detail_screen.util.toVid

@Composable
fun DetailScreenContent(
    state: DetailScreenUiState,
) {
    Column(
        Modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ) {
        if (state.channel != null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .clip(RoundedCornerShape(8.dp))
            ) {
                SimpleAsyncImage(
                    model = state.channel.bannerUrl + "=w1707-fcrop64=1,00005a57ffffa5a8-k-c0xffffffff-no-nd-rj",
                    contentDescription = state.channel.title,
                    inspectionModeImg = painterResource(R.drawable.channels4_banner),
                )
            }
            Spacer(Modifier.height(16.dp))
            Box(
                modifier = Modifier
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SimpleAsyncImage(
                        model = state.channel.profileUrl,
                        contentDescription = state.channel.title,
                        inspectionModeImg = painterResource(R.drawable.channels4_profile),
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                    )
                    Spacer(Modifier.width(16.dp))
                    Box() {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = "${state.channel.title}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "${state.channel.handle}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Normal
                            )
                            Row {
                                Text(
                                    text = "${state.channel.subscriberCount?.toSub()}",
                                    fontSize = 12.sp,
                                    color = LocalContentColor.current.copy(0.8f)
                                )
                                Text(
                                    text = "•",
                                    fontSize = 12.sp,
                                    color = LocalContentColor.current.copy(0.8f),
                                    modifier = Modifier.padding(horizontal = 4.dp)
                                )
                                Text(
                                    text = "${state.channel.videoCount?.toVid()}",
                                    fontSize = 12.sp,
                                    color = LocalContentColor.current.copy(0.8f)
                                )
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            Box(
                modifier = Modifier
            ) {
                Text(
                    text = "${state.channel.description?.replace("\\n", "\n")}",
                    fontSize = 12.sp,
                    color = LocalContentColor.current.copy(0.8f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}