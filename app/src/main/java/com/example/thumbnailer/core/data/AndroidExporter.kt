package com.example.thumbnailer.core.data

import android.app.DownloadManager
import android.content.Context
import android.os.Environment
import android.widget.Toast
import androidx.core.net.toUri
import com.example.thumbnailer.core.domain.Exporter

class AndroidExporter(
    private val context: Context,
) : Exporter {

    private val downloadManager = context.getSystemService(DownloadManager::class.java)

    override fun downloadFile(url: String): Long {
        val request = DownloadManager.Request(url.toUri())
            .setMimeType("image/jpeg")
            .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            .setTitle("image.jpg")
            .setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "image.jpg")
        Toast.makeText(context, "Download started...", Toast.LENGTH_SHORT).show()
        return downloadManager.enqueue(request)
    }
}