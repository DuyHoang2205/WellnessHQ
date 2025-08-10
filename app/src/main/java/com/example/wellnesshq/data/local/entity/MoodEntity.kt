package com.example.wellnesshq.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mood_entries")
data class MoodEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val mood: String,
    val note: String = "",
    val date: String,
    val color: Long,
    val timestamp: Long = System.currentTimeMillis()
)