package com.daymark.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Feather-style icons for habit tracking.
 *
 * Maps the 12 habit icon IDs to Compose Icons.
 * Uses Material Icons as closest visual match to Feather SVG.
 */
object HabitIcons {
    val book: ImageVector = Icons.Outlined.MenuBook
    val activity: ImageVector = Icons.Outlined.FitnessCenter
    val droplet: ImageVector = Icons.Outlined.WaterDrop
    val moon: ImageVector = Icons.Outlined.DarkMode
    val smile: ImageVector = Icons.Outlined.EmojiEmotions
    val clock: ImageVector = Icons.Outlined.AccessTime
    val heart: ImageVector = Icons.Outlined.FavoriteBorder
    val star: ImageVector = Icons.Outlined.StarOutline
    val zap: ImageVector = Icons.Outlined.Bolt
    val target: ImageVector = Icons.Outlined.MyLocation
    val sun: ImageVector = Icons.Outlined.WbSunny
    val pen: ImageVector = Icons.Outlined.Edit

    // Additional
    val check: ImageVector = Icons.Outlined.Check
    val trash: ImageVector = Icons.Outlined.DeleteOutline
    val list: ImageVector = Icons.Outlined.ListAlt

    /** Get icon by its string key */
    fun byKey(key: String): ImageVector = when (key) {
        "book" -> book
        "activity" -> activity
        "droplet" -> droplet
        "moon" -> moon
        "smile" -> smile
        "clock" -> clock
        "heart" -> heart
        "star" -> star
        "zap" -> zap
        "target" -> target
        "sun" -> sun
        "pen" -> pen
        "check" -> check
        "trash" -> trash
        "list" -> list
        else -> star
    }

    /** All selectable icon keys (for the icon picker) */
    val selectableKeys: List<String> = listOf(
        "book", "activity", "droplet", "moon",
        "smile", "clock", "heart", "star",
        "zap", "target", "sun", "pen"
    )

    /** Tint color for each icon key */
    fun tint(key: String): Long = when (key) {
        "book" -> 0xFF0071E3
        "activity" -> 0xFF34C759
        "droplet" -> 0xFF5AC8FA
        "moon" -> 0xFF8E8E93
        "smile" -> 0xFFFF9F0A
        "clock" -> 0xFF8E8E93
        "heart" -> 0xFFFF3B30
        "star" -> 0xFFFF9F0A
        "zap" -> 0xFFFF9F0A
        "target" -> 0xFFFF3B30
        "sun" -> 0xFFFF9F0A
        "pen" -> 0xFF8E8E93
        else -> 0xFF8E8E93
    }
}
