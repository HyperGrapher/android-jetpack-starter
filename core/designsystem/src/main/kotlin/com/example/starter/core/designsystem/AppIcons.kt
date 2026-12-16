package com.example.starter.core.designsystem

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Timeline
import androidx.compose.ui.graphics.vector.ImageVector

/** Default icons used by the five-tab shell. Replace these when adapting the template. */
object AppIcons {
    val Home: ImageVector get() = Icons.Outlined.Home
    val Search: ImageVector get() = Icons.Outlined.Search
    val Activity: ImageVector get() = Icons.Outlined.Timeline
    val Saved: ImageVector get() = Icons.Outlined.BookmarkBorder
    val Profile: ImageVector get() = Icons.Outlined.PersonOutline
}
