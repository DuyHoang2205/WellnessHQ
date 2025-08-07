package com.example.wellnesshq.domain.repository

import com.example.wellnesshq.data.remote.api.QuotesApi
import com.example.wellnesshq.domain.model.Quote

class QuoteRepositoryImpl(
    private val api: QuotesApi
) : QuoteRepository {

    override suspend fun getQuotes(): List<Quote> {
        return api.getRandomQuotes().map {
            Quote(text = it.text, author = it.author)
        }
    }
}