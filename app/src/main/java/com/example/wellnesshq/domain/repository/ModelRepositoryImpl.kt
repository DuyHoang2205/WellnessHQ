package com.example.wellnesshq.data.repository

import com.example.wellnesshq.data.local.dao.MoodDao
import com.example.wellnesshq.data.local.entity.MoodEntity
import com.example.wellnesshq.domain.model.MoodEntry
import com.example.wellnesshq.domain.repository.MoodRepository

class MoodRepositoryImpl(private val dao: MoodDao) : MoodRepository {
    private fun MoodEntity.toModel() = MoodEntry(id, mood, note, date)
    private fun MoodEntry.toEntity() = MoodEntity(id, mood, note, date)

    override suspend fun getAllMoods(): List<MoodEntry> = dao.getAllMoods().map { it.toModel() }
    override suspend fun addMood(entry: MoodEntry) = dao.insert(entry.toEntity())
}
