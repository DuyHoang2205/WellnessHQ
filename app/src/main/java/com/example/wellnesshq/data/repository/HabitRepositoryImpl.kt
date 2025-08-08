package com.example.wellnesshq.data.repository

import com.example.wellnesshq.data.local.dao.HabitDao
import com.example.wellnesshq.data.local.entity.HabitEntity
import com.example.wellnesshq.domain.model.Habit
import com.example.wellnesshq.domain.repository.HabitRepository

class HabitRepositoryImpl(private val dao: HabitDao) : HabitRepository {
    private fun HabitEntity.toModel() = Habit(id, name, isCompleted, date)
    private fun Habit.toEntity() = HabitEntity(id, name, isCompleted, date)

    override suspend fun getHabitsByDate(date: String): List<Habit> =
        dao.getHabitsByDate(date).map { it.toModel() }

    override suspend fun addHabit(habit: Habit) {
        dao.insert(habit.toEntity())
    }

    override suspend fun updateHabit(habit: Habit) {
        dao.update(habit.toEntity())
    }
}
