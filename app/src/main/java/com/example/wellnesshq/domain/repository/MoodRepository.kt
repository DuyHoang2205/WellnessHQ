package com.example.wellnesshq.domain.repository

import com.example.wellnesshq.domain.model.MoodEntry

interface MoodRepository {
    suspend fun insertMood(entry: MoodEntry)
    suspend fun getMoodsByDate(date: String): List<MoodEntry>
    suspend fun getAllMoods(): List<MoodEntry>
    suspend fun deleteMood(id: Int)
}