package com.example.wellnesshq.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.wellnesshq.data.local.entity.MoodEntity

@Dao
interface MoodDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMood(mood: MoodEntity)

    @Query("SELECT * FROM mood_entries WHERE date = :date")
    suspend fun getMoodByDate(date: String): List<MoodEntity>

    @Query("SELECT * FROM mood_entries ORDER BY date DESC")
    suspend fun getAllMoods(): List<MoodEntity>

    @Query("DELETE FROM mood_entries")
    suspend fun clearAll()

    @Query("DELETE FROM mood_entries WHERE id = :id")
    suspend fun deleteById(id: Int)
}
