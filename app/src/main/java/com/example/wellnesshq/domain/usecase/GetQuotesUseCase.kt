package com.example.wellnesshq.domain.usecase

import com.example.wellnesshq.data.local.entity.QuoteEntity
import com.example.wellnesshq.domain.model.Quote
import com.example.wellnesshq.domain.repository.QuoteRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetQuotesUseCase @Inject constructor(
    private val repo: QuoteRepository
) {
    operator fun invoke(): Flow<List<Quote>> = repo.observeQuotes()
}