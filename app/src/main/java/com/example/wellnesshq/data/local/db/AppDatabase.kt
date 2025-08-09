package com.example.wellnesshq.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.wellnesshq.data.local.dao.HabitDao
import com.example.wellnesshq.data.local.dao.MoodDao
import com.example.wellnesshq.data.local.entity.HabitEntity
import com.example.wellnesshq.data.local.entity.MoodEntity

@Database(
    entities = [HabitEntity::class, MoodEntity::class],
    version = 1,
    exportSchema = false // no more warning
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun habitDao(): HabitDao
    abstract fun moodDao(): MoodDao
}
