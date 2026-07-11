package com.daymark.data.local

import androidx.room.*
import com.daymark.data.model.Habit
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao {

    /** Observe all habits ordered by sortOrder then createdAt */
    @Query("SELECT * FROM habits ORDER BY sortOrder ASC, createdAt ASC")
    fun observeAll(): Flow<List<Habit>>

    /** Get all habits synchronously (for workers / export) */
    @Query("SELECT * FROM habits ORDER BY sortOrder ASC, createdAt ASC")
    suspend fun getAll(): List<Habit>

    /** Get a single habit by ID */
    @Query("SELECT * FROM habits WHERE id = :id")
    suspend fun getById(id: String): Habit?

    /** Insert a new habit. On conflict (same ID), replace. */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(habit: Habit)

    /** Update an existing habit */
    @Update
    suspend fun update(habit: Habit)

    /** Delete a habit by ID */
    @Query("DELETE FROM habits WHERE id = :id")
    suspend fun deleteById(id: String)

    /** Count total habits */
    @Query("SELECT COUNT(*) FROM habits")
    suspend fun count(): Int
}
