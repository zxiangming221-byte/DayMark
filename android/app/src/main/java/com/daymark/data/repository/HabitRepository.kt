package com.daymark.data.repository

import com.daymark.data.local.AppDatabase
import com.daymark.data.model.DailyCheck
import com.daymark.data.model.Habit
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class HabitRepository(private val db: AppDatabase) {

    private val habitDao = db.habitDao()
    private val checkDao = db.dailyCheckDao()
    private val dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

    // ── Habits ────────────────────────────────────────────────

    fun observeHabits(): Flow<List<Habit>> = habitDao.observeAll()

    suspend fun getAllHabits(): List<Habit> = habitDao.getAll()

    suspend fun getHabit(id: String): Habit? = habitDao.getById(id)

    suspend fun saveHabit(habit: Habit) = habitDao.insert(habit)

    suspend fun updateHabit(habit: Habit) = habitDao.update(habit)

    suspend fun deleteHabit(id: String) = habitDao.deleteById(id)

    suspend fun countHabits(): Int = habitDao.count()

    // ── Daily Checks ──────────────────────────────────────────

    fun todayKey(): String = LocalDate.now().format(dateFormatter)

    fun dateKey(date: LocalDate): String = date.format(dateFormatter)

    fun observeChecksByDate(date: String): Flow<List<DailyCheck>> =
        checkDao.observeByDate(date)

    suspend fun isCheckedToday(habitId: String): Boolean =
        checkDao.isChecked(habitId, todayKey())

    /**
     * Toggle a check for today. Returns true if newly checked, false if unchecked.
     */
    suspend fun toggleCheck(habitId: String): Boolean {
        val today = todayKey()
        return if (checkDao.isChecked(habitId, today)) {
            checkDao.delete(habitId, today)
            false
        } else {
            checkDao.insert(DailyCheck(habitId = habitId, date = today))
            true
        }
    }

    /**
     * Calculate the current streak (consecutive days from today backward).
     */
    suspend fun getStreak(habitId: String): Int {
        val checks = checkDao.getByHabitId(habitId)
            .map { it.date }
            .toSet()
        var streak = 0
        var date = LocalDate.now()
        while (checks.contains(date.format(dateFormatter))) {
            streak++
            date = date.minusDays(1)
        }
        return streak
    }

    /**
     * Get completion rate for a week.
     * @return Pair of (daily rates 0-100 for each day, total habits count)
     */
    suspend fun getWeekRates(weekDates: List<String>): Pair<List<Int>, Int> {
        val totalHabits = habitDao.count()
        if (totalHabits == 0) return Pair(List(7) { 0 }, 0)

        val rates = weekDates.map { date ->
            val checks = checkDao.getByDate(date)
            val done = checks.count { check ->
                // Verify habit still exists
                habitDao.getById(check.habitId) != null
            }
            ((done.toFloat() / totalHabits) * 100).toInt()
        }
        return Pair(rates, totalHabits)
    }

    // ── Export / Import ───────────────────────────────────────

    data class BackupData(
        val version: Int = 1,
        val exportedAt: String = "",
        val habits: List<Habit> = emptyList(),
        val checks: List<DailyCheck> = emptyList()
    )

    suspend fun exportData(): BackupData {
        return BackupData(
            version = 1,
            exportedAt = java.time.Instant.now().toString(),
            habits = habitDao.getAll(),
            checks = checkDao.getAll()
        )
    }

    suspend fun importData(data: BackupData) {
        // Replace habits
        habitDao.getAll().forEach { habitDao.deleteById(it.id) }
        data.habits.forEach { habitDao.insert(it) }

        // Replace checks
        checkDao.deleteAll()
        checkDao.insertAll(data.checks)
    }
}
