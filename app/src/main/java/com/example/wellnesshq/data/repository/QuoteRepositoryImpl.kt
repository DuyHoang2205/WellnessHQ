package com.example.wellnesshq.data.repository

import com.example.wellnesshq.data.local.dao.QuoteDao
import com.example.wellnesshq.data.local.entity.QuoteEntity
import com.example.wellnesshq.data.remote.api.QuoteApi
import com.example.wellnesshq.domain.model.Quote
import com.example.wellnesshq.domain.repository.QuoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class QuoteRepositoryImpl @Inject constructor(
    private val api: QuoteApi,
    private val dao: QuoteDao
) : QuoteRepository {

    override fun observeQuotes(): Flow<List<Quote>> =
        dao.observeAll().map { list ->
            list.map { Quote(text = it.text, author = it.author) }
        }

    override suspend fun refreshQuotes() {
        val remote = api.getRandomQuotes()
        val mapped = remote.map { QuoteEntity(text = it.q.trim(), author = it.a.trim()) }
        dao.clear()
        dao.insertAll(mapped)
    }
}
