package com.example.wellnesshq.domain.usecase

import com.example.wellnesshq.domain.repository.QuoteRepository
import com.example.wellnesshq.domain.model.Quote

class GetQuotesUseCase @Inject constructor(
    private val repository: QuoteRepository
) {
    suspend operator fun invoke(): List<Quote> {
        return repository.getQuotes()
    }
}