package com.example.wellnesshq.domain.usecase

import com.example.wellnesshq.domain.model.Habit
import com.example.wellnesshq.domain.repository.HabitRepository
import javax.inject.Inject

class AddHabitUseCase @Inject constructor(
    private val repo: HabitRepository
) {
    suspend operator fun invoke(habit: Habit) = repo.addHabit(habit)
}