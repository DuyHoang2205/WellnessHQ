package com.example.wellnesshq.data.local.dao

import androidx.room.*
import com.example.wellnesshq.data.local.entity.HabitEntity

@Dao
interface HabitDao {

    // 1. Fetch habits for a specific date
    @Query("SELECT * FROM habits WHERE date = :date")
    suspend fun getHabitsByDate(date: String): List<HabitEntity>

    // 2. Insert a single habit
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(habit: HabitEntity)

    // 3. Insert multiple habits (used for fallback or batch entry)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(habits: List<HabitEntity>)

    // 4. Update habit (e.g., toggle completion)
    @Update
    suspend fun update(habit: HabitEntity)

    // 5. Get the most recent day's habits (used to auto-fill fallback habits)
    @Query("SELECT * FROM habits ORDER BY date DESC LIMIT 3")
    suspend fun getMostRecentHabits(): List<HabitEntity>

    // 6. Delete a single habit
    @Delete
    suspend fun delete(habit: HabitEntity)

    // 7. Delete all habits for a specific date
    @Query("DELETE FROM habits WHERE date = :date")
    suspend fun deleteHabitsByDate(date: String)

    // 8. Clear entire table
    @Query("DELETE FROM habits")
    suspend fun clearAll()

    // 9. Filter completed habits by date
    @Query("SELECT * FROM habits WHERE date = :date AND isCompleted = 1")
    suspend fun getCompletedHabits(date: String): List<HabitEntity>

    // 10. Filter incomplete habits by date
    @Query("SELECT * FROM habits WHERE date = :date AND isCompleted = 0")
    suspend fun getIncompleteHabits(date: String): List<HabitEntity>
}
