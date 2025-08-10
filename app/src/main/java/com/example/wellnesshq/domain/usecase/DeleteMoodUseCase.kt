package com.example.wellnesshq.domain.usecase

import com.example.wellnesshq.domain.repository.MoodRepository
import javax.inject.Inject

class DeleteMoodUseCase @Inject constructor(
    private val repo: MoodRepository
) {
    suspend operator fun invoke(id: Int) = repo.deleteMood(id)
}
