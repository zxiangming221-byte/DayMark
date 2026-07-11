package com.daymark.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * A habit that the user wants to track daily.
 *
 * @property id Unique identifier (UUID-style string)
 * @property name Display name (e.g., "阅读 30 分钟")
 * @property icon Icon key from the icon library (e.g., "book", "activity")
 * @property sortOrder Position for custom ordering (lower = first)
 * @property createdAt Timestamp when the habit was created
 */
@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey
    val id: String,
    val name: String,
    val icon: String = "book",
    val sortOrder: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)
