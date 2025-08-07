package com.example.wellnesshq.data.remote.api

import com.example.wellnesshq.data.remote.dto.QuoteDto
import retrofit2.http.GET

interface QuotesApi {
    @GET("quotes/random/5")
    suspend fun getRandomQuotes(): List<QuoteDto>
}