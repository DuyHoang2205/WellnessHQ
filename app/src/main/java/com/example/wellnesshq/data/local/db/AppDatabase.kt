package com.example.wellnesshq.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.wellnesshq.data.local.dao.HabitDao
import com.example.wellnesshq.data.local.dao.MoodDao
import com.example.wellnesshq.data.local.dao.QuoteDao
import com.example.wellnesshq.data.local.entity.HabitEntity
import com.example.wellnesshq.data.local.entity.MoodEntity
import com.example.wellnesshq.data.local.entity.QuoteEntity

@Database(entities = [HabitEntity::class, MoodEntity::class, QuoteEntity::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun habitDao(): HabitDao
    abstract fun moodDao(): MoodDao
    abstract fun quoteDao(): QuoteDao
}

