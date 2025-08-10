package com.example.wellnesshq.domain.model

import java.sql.Timestamp

/** A mood entry with emoji, optional note, and timestamp */
data class MoodEntry(
    val id: Int = 0,
    val mood: String,
    val note: String,
    val date: String,
    val color: Long,
    val timestamp: Long = System.currentTimeMillis()
)