package com.example.wellnesshq.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class QuoteDto(
    val q: String,
    val a: String
)