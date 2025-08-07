package com.example.wellnesshq.domain.usecase

import com.example.wellnesshq.domain.model.MoodEntry
import com.example.wellnesshq.domain.repository.MoodRepository
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class GetAllMoodsUseCase(private val repo: MoodRepository) {
    suspend operator fun invoke(): List<MoodEntry> {
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        return repo.getMoodsByDate(today)
    }
}
