package com.example.wellnesshq.domain.repository

import com.example.wellnesshq.domain.model.Quote

interface QuoteRepository {
    suspend fun getQuotes(): List<Quote>
}