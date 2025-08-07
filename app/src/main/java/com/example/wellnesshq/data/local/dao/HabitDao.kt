package com.example.wellnesshq.data.local.dao

import androidx.room.*
import com.example.wellnesshq.data.local.entity.HabitEntity

@Dao
interface HabitDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE) // checking
    suspend fun insert(habit: HabitEntity)

    @Update
    suspend fun update(habit: HabitEntity)

    @Query("SELECT * FROM habits WHERE date = :date")
    suspend fun getHabitsByDate(date: String): List<HabitEntity>

    @Delete
    suspend fun delete(habit: HabitEntity)

    @Query("DELETE FROM habits")
    suspend fun clearAll()

    @Query("UPDATE habits SET isCompleted = :isCompleted WHERE id = :id")
    suspend fun updateCompletion(id: Int, isCompleted: Boolean)
}