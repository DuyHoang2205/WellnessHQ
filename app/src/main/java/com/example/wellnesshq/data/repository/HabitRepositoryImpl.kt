// app/src/main/java/com/example/wellnesshq/data/repository/HabitRepositoryImpl.kt
package com.example.wellnesshq.data.repository

import com.example.wellnesshq.data.local.dao.HabitDao
import com.example.wellnesshq.data.local.entity.HabitEntity
import com.example.wellnesshq.domain.model.Habit
import com.example.wellnesshq.domain.repository.HabitRepository
import javax.inject.Inject

class HabitRepositoryImpl @Inject constructor(
    private val dao: HabitDao
) : HabitRepository {

    private fun HabitEntity.toModel() = Habit(id, name, isCompleted, date)
    private fun Habit.toEntity() = HabitEntity(id, name, isCompleted, date)

    override suspend fun getHabitsByDate(date: String): List<Habit> {
        val todayHabits = dao.getHabitsByDate(date)
        if (todayHabits.isNotEmpty()) return todayHabits.map { it.toModel() }

        val fallback = dao.getMostRecentHabits().map {
            HabitEntity(id = 0, name = it.name, isCompleted = false, date = date)
        }
        if (fallback.isNotEmpty()) {
            dao.insertAll(fallback)
            return fallback.map { it.toModel() }
        }

        val defaultHabits = listOf(
            HabitEntity(name = "Drink Water", isCompleted = false, date = date),
            HabitEntity(name = "Walk 10 Minutes", isCompleted = false, date = date),
            HabitEntity(name = "Deep Breathing", isCompleted = false, date = date)
        )
        dao.insertAll(defaultHabits)
        return defaultHabits.map { it.toModel() }
    }

    override suspend fun addHabit(habit: Habit) {
        dao.insert(habit.toEntity())
    }

    override suspend fun updateHabit(habit: Habit) {
        dao.update(habit.toEntity())
    }

    override suspend fun deleteHabit(habit: Habit) {
        dao.delete(habit.toEntity())
    }
}
