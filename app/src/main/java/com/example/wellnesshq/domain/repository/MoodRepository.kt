package com.example.wellnesshq.domain.repository

import com.example.wellnesshq.domain.model.MoodEntry

interface MoodRepository {
    suspend fun getAllMoods(): List<MoodEntry>
    suspend fun addMood(entry: MoodEntry)
}