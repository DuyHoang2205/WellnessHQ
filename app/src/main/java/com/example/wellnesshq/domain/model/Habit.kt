package com.example.wellnesshq.domain.model

data class Habit(
    val id: Int = 0,
    val name: String,
    val isCompleted: Boolean,
    val date: String
)