package com.daymark.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * A single daily check-in for a habit.
 *
 * Uses composite key [habitId, date] to ensure one check per habit per day.
 *
 * @property habitId Foreign key to Habit.id
 * @property date Date string in "YYYY-MM-DD" format
 * @property checkedAt Timestamp when the check was performed
 */
@Entity(
    tableName = "daily_checks",
    primaryKeys = ["habitId", "date"]
)
data class DailyCheck(
    val habitId: String,
    val date: String,          // "YYYY-MM-DD"
    val checkedAt: Long = System.currentTimeMillis()
)
