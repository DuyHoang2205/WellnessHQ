package com.example.wellnesshq.data.local.dao

import androidx.room.*
import com.example.wellnesshq.data.local.entity.HabitEntity

@Dao
interface HabitDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(habit: HabitEntity)

    @Update
    suspend fun update(habit: HabitEntity)

    @Query("SELECT * FROM habits WHERE date = :date")
    suspend fun getHabitsByDate(date: String): List<HabitEntity>
}