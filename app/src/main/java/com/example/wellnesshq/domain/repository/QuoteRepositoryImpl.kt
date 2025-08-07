package com.example.wellnesshq.data.repository

import com.example.wellnesshq.data.remote.api.QuoteApi
import com.example.wellnesshq.domain.model.Quote
import com.example.wellnesshq.domain.repository.QuoteRepository

class QuoteRepositoryImpl(
    private val api: QuoteApi
) : QuoteRepository {
    override suspend fun getQuotes(): List<Quote> =
        api.getQuotes().map { Quote(text = it.q, author = it.a) }
}