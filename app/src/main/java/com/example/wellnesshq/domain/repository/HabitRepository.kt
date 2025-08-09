package com.example.wellnesshq.domain.repository

import com.example.wellnesshq.domain.model.Habit

interface HabitRepository {
    suspend fun getHabitsByDate(date: String): List<Habit>
    suspend fun addHabit(habit: Habit)
    suspend fun updateHabit(habit: Habit)
    suspend fun deleteHabit(habit: Habit)
}
