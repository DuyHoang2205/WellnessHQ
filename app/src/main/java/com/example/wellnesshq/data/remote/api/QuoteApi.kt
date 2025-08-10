package com.example.wellnesshq.data.remote.api

import com.example.wellnesshq.data.remote.dto.QuoteDto
import retrofit2.http.GET

interface QuoteApi {
    @GET("random")
    suspend fun getRandomQuotes(): List<QuoteDto>
}
