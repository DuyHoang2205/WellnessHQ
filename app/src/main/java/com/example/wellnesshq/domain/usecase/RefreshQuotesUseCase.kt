package com.example.wellnesshq.domain.usecase

import com.example.wellnesshq.domain.repository.QuoteRepository
import javax.inject.Inject

class RefreshQuotesUseCase @Inject constructor(
    private val repo: QuoteRepository
) {
    suspend operator fun invoke() = repo.refreshQuotes()
}