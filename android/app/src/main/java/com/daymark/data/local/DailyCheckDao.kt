package com.daymark.data.local

import androidx.room.*
import com.daymark.data.model.DailyCheck
import kotlinx.coroutines.flow.Flow

@Dao
interface DailyCheckDao {

    /** Observe all checks for a specific date */
    @Query("SELECT * FROM daily_checks WHERE date = :date")
    fun observeByDate(date: String): Flow<List<DailyCheck>>

    /** Get all checks for a specific date (synchronous) */
    @Query("SELECT * FROM daily_checks WHERE date = :date")
    suspend fun getByDate(date: String): List<DailyCheck>

    /** Get checks for a range of dates */
    @Query("SELECT * FROM daily_checks WHERE date BETWEEN :startDate AND :endDate")
    suspend fun getByDateRange(startDate: String, endDate: String): List<DailyCheck>

    /** Check if a habit is checked on a given date */
    @Query("SELECT EXISTS(SELECT 1 FROM daily_checks WHERE habitId = :habitId AND date = :date)")
    suspend fun isChecked(habitId: String, date: String): Boolean

    /** Insert or update a check */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(check: DailyCheck)

    /** Remove a check (undo) */
    @Query("DELETE FROM daily_checks WHERE habitId = :habitId AND date = :date")
    suspend fun delete(habitId: String, date: String)

    /** Get all checks for a habit (for streak calculation) */
    @Query("SELECT * FROM daily_checks WHERE habitId = :habitId ORDER BY date DESC")
    suspend fun getByHabitId(habitId: String): List<DailyCheck>

    /** Get all checks (for export) */
    @Query("SELECT * FROM daily_checks")
    suspend fun getAll(): List<DailyCheck>

    /** Replace all checks (for import) */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(checks: List<DailyCheck>)

    /** Delete all checks */
    @Query("DELETE FROM daily_checks")
    suspend fun deleteAll()
}
