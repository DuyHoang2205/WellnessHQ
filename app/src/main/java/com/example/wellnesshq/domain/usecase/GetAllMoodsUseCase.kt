package com.example.wellnesshq.domain.usecase

import com.example.wellnesshq.domain.model.MoodEntry
import com.example.wellnesshq.domain.repository.MoodRepository

class GetAllMoodsUseCase(private val repo: MoodRepository) {
    suspend operator fun invoke(): List<MoodEntry> = repo.getAllMoods()
}