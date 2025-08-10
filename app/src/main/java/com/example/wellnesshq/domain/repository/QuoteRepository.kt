package com.example.wellnesshq.domain.repository

import com.example.wellnesshq.domain.model.Quote
import kotlinx.coroutines.flow.Flow

interface QuoteRepository {
    fun observeQuotes(): Flow<List<Quote>>
    suspend fun refreshQuotes()
}
