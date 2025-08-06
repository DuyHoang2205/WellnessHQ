package com.example.wellnesshq.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.wellnesshq.data.local.entity.MoodEntity

@Dao
interface MoodDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(mood: MoodEntity)

    @Query("SELECT * FROM mood_entries ORDER BY date DESC")
    suspend fun getAllMoods(): List<MoodEntity>

    @Query("SELECT * FROM mood_entries WHERE date = :date")
    suspend fun getMoodsByDate(date: String): List<MoodEntity>
}