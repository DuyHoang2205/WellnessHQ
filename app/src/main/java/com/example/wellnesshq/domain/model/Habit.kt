package com.example.wellnesshq.domain.model

/** A daily habit to complete */
data class Habit(
    val id: Int = 0,
    val name: String,
    val isCompleted: Boolean = false,
    val date: String,
    val source: String = "user" // "user" or "system"
)
