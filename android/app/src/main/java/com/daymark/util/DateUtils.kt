package com.daymark.util

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.WeekFields
import java.util.Locale

object DateUtils {
    private val displayFormatter = DateTimeFormatter.ofPattern("yyyy年M月d日", Locale.CHINESE)
    private val keyFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    private val weekLabelFormatter = DateTimeFormatter.ofPattern("M月d日", Locale.CHINESE)

    /** "YYYY-MM-DD" key for a given LocalDate */
    fun dateKey(date: LocalDate): String = date.format(keyFormatter)

    /** Today's date key */
    fun todayKey(): String = LocalDate.now().format(keyFormatter)

    /** Chinese weekday name */
    fun weekdayChinese(date: LocalDate = LocalDate.now()): String {
        val names = listOf("星期一", "星期二", "星期三", "星期四", "星期五", "星期六", "星期日")
        return names[date.dayOfWeek.value - 1]
    }

    /** Display date like "2026年7月11日" */
    fun displayDate(date: LocalDate = LocalDate.now()): String = date.format(displayFormatter)

    /**
     * Get the Monday-Sunday week range for a given offset from current week.
     * offset 0 = current week, -1 = last week.
     */
    fun getWeekRange(offset: Int): WeekRange {
        val today = LocalDate.now()
        val weekFields = WeekFields.of(Locale.getDefault())
        val monday = today
            .with(weekFields.dayOfWeek(), 1)  // Monday
            .plusWeeks(offset.toLong())

        val dates = (0..6).map { monday.plusDays(it.toLong()) }
        val dateKeys = dates.map { dateKey(it) }
        val label = "${monday.format(weekLabelFormatter)} — ${dates[6].format(weekLabelFormatter)}"

        return WeekRange(
            label = label,
            dateKeys = dateKeys,
            isCurrentWeek = offset == 0,
            monday = monday
        )
    }

    data class WeekRange(
        val label: String,
        val dateKeys: List<String>,
        val isCurrentWeek: Boolean,
        val monday: LocalDate
    )

    /** Short day label for chart x-axis */
    val shortDayLabels = listOf("一", "二", "三", "四", "五", "六", "日")

    /** Get today's index in Mon-Sun (0=Mon, 6=Sun) */
    fun todayDayIndex(): Int {
        val value = LocalDate.now().dayOfWeek.value  // 1=Mon, 7=Sun
        return value - 1
    }
}
