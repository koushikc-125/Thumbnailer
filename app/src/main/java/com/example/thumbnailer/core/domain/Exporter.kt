package com.example.thumbnailer.core.domain

interface Exporter {
    fun downloadFile(url: String): Long
}