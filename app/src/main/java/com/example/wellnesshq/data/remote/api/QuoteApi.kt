package com.example.wellnesshq.data.remote.api

import com.example.wellnesshq.data.remote.dto.QuoteDto
import retrofit2.http.GET

// Service
interface QuoteApi {
    // Returns: [{"q":"quote text","a":"author"}]
    @GET("api/random")
    suspend fun getRandomQuotes(): List<QuoteDto>
}

// Model
@kotlinx.serialization.Serializable
data class QuoteDto(
    val q: String,
    val a: String
)