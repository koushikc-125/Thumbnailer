package com.example.thumbnailer.detail_screen.util

import android.icu.text.DecimalFormat
import android.icu.text.NumberFormat
import java.util.Locale
import kotlin.math.floor

fun String.toSub(): String {
    val num = this.toIntOrNull() ?: return "Invalid count"
    return when {
        num >= 1000000 -> {
            val millions = num.toDouble() / 1000000.0
            when {
                millions >= 10 -> {
                    "${floor(millions).toLong()}M subscribers"
                }

                else -> {
                    val df = DecimalFormat("#.##")
                    "${df.format(millions)}M subscribers"
                }
            }

        }

        num >= 1000 -> {
            val thousands = num.toDouble() / 1000.0
            when {
                thousands >= 100 ->{
                    "${floor(thousands).toLong()}K subscribers"
                }
                else -> {
                    val df = DecimalFormat("#.#")
                    "${df.format(thousands)}K subscribers"
                }
            }
        }

        else -> {
            return "${NumberFormat.getNumberInstance(Locale.US).format(num)} subscribers "
        }
    }
}

fun String.toVid(): String {
    val num = this.toIntOrNull() ?: return "Invalid"
    return when {
        num >= 1000000 -> {
            val millions = num.toDouble() / 1000000.0
            val df = DecimalFormat("#.#")
            return "${df.format(millions)}M videos"
        }

        num >= 1000 -> {
            val thousands = num.toDouble() / 1000.0
            val df = DecimalFormat("#.#")
            "${df.format(thousands)}K videos"
        }

        else -> {
            "${NumberFormat.getNumberInstance(Locale.US).format(num)} videos"
        }
    }
}
