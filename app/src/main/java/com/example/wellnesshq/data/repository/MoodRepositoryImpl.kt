package com.example.wellnesshq.data.repository

import com.example.wellnesshq.data.local.dao.MoodDao
import com.example.wellnesshq.data.local.entity.MoodEntity
import com.example.wellnesshq.domain.model.MoodEntry
import com.example.wellnesshq.domain.repository.MoodRepository
import javax.inject.Inject

class MoodRepositoryImpl @Inject constructor(
    private val dao: MoodDao
) : MoodRepository {

    override suspend fun insertMood(entry: MoodEntry) {
        dao.insertMood(
            MoodEntity(
                id = entry.id,
                mood = entry.mood,
                note = entry.note,
                date = entry.date,
                color = entry.color,
                timestamp = entry.timestamp
            )
        )
    }

    override suspend fun getMoodsByDate(date: String): List<MoodEntry> {
        return dao.getMoodByDate(date).map {
            MoodEntry(
                id = it.id,
                mood = it.mood,
                note = it.note,
                date = it.date,
                color = it.color,
                timestamp = it.timestamp
            )
        }
    }

    override suspend fun getAllMoods(): List<MoodEntry> {
        return dao.getAllMoods().map {
            MoodEntry(
                id = it.id,
                mood = it.mood,
                note = it.note,
                date = it.date,
                color = it.color,
                timestamp = it.timestamp
            )
        }
    }
    override suspend fun deleteMood(id: Int) {
        dao.deleteById(id)
    }
}
