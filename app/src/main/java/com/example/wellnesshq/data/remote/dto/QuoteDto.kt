package com.example.wellnesshq.data.remote.dto

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class QuoteDto(
    @SerialName("q") val q: String,
    @SerialName("a") val a: String
)