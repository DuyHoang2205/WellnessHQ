package com.example.wellnesshq.domain.usecase

import com.example.wellnesshq.domain.model.Quote
import com.example.wellnesshq.domain.repository.QuoteRepository

class GetQuotesUseCase(private val repo: QuoteRepository) {
    suspend operator fun invoke(): List<Quote> = repo.getQuotes()
}