package com.example.wellnesshq.domain.repository

import com.example.wellnesshq.data.remote.api.QuoteApi
import com.example.wellnesshq.domain.model.Quote
import javax.inject.Inject

class QuoteRepositoryImpl @Inject constructor(
    private val api: QuoteApi
) : QuoteRepository {

    override suspend fun getQuotes(): List<Quote> {
        return api.getRandomQuotes().map {
            Quote(text = it.text, author = it.author)
        }
    }
}
