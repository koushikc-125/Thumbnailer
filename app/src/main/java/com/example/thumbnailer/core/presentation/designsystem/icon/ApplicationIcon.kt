package com.example.thumbnailer.core.presentation.designsystem.icon

import androidx.annotation.DrawableRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SmartDisplay
import androidx.compose.material.icons.outlined.SmartDisplay
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.ArrowBackIosNew
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.thumbnailer.R

sealed class ApplicationIcon {
    data class VectorIcon(val icon: ImageVector) : ApplicationIcon()
    data class ResourceIcon(@DrawableRes val resId: Int) : ApplicationIcon()

    companion object {
        val Add = VectorIcon(Icons.Rounded.Add)
        val Back = VectorIcon(Icons.Rounded.ArrowBackIosNew)
        val Clear = VectorIcon(Icons.Rounded.Clear)
        val Search = VectorIcon(Icons.Rounded.Search)
        val Warning = VectorIcon(Icons.Rounded.Warning)
        val Option = VectorIcon(Icons.Rounded.MoreVert)
        val VideoFill = VectorIcon(Icons.Filled.SmartDisplay)
        val Video = VectorIcon(Icons.Outlined.SmartDisplay)
        val Shorts = ResourceIcon(R.drawable.shorts_icon)
        val ShortsFill = ResourceIcon(R.drawable.shorts_icon_fill)
        val Download = VectorIcon(Icons.Rounded.Download)
    }
}