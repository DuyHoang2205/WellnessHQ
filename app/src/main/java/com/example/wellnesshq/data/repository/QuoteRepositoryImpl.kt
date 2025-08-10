package com.example.wellnesshq.data.repository

import androidx.constraintlayout.helper.widget.Flow
import com.example.wellnesshq.data.local.dao.QuoteDao
import com.example.wellnesshq.data.remote.api.QuoteApi
import com.example.wellnesshq.domain.model.Quote
import com.example.wellnesshq.domain.repository.QuoteRepository
import javax.inject.Inject

class QuoteRepositoryImpl @Inject constructor(
    private val api: QuoteApi,
    private val dao: QuoteDao
) {
    fun quotes(): Flow<List<QuoteEntity>> = dao.observeAll()

    suspend fun refresh() {
        val remote = api.getRandomQuotes()  // use your existing API method
        val mapped = remote.map { QuoteEntity(text = it.q.trim(), author = it.a.trim()) }
        dao.clear()
        dao.insertAll(mapped)
    }
}

