package com.example.wellnesshq.domain.usecase

import com.example.wellnesshq.domain.model.MoodEntry
import com.example.wellnesshq.domain.repository.MoodRepository
import javax.inject.Inject

class GetMoodsByDateUseCase @Inject constructor(
    private val repo: MoodRepository
) {
    suspend operator fun invoke(date: String): List<MoodEntry> = repo.getMoodsByDate(date)
}
