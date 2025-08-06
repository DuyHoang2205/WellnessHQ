// File: app/src/main/java/com/example/wellnesshq/data/local/db/AppDatabase.kt
package com.example.wellnesshq.data.local.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.wellnesshq.data.local.dao.HabitDao
import com.example.wellnesshq.data.local.dao.MoodDao
import com.example.wellnesshq.data.local.entity.HabitEntity
import com.example.wellnesshq.data.local.entity.MoodEntity

@Database(entities = [HabitEntity::class, MoodEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun habitDao(): HabitDao
    abstract fun moodDao(): MoodDao

    companion object {
        @Volatile private var instance: AppDatabase? = null
        fun getInstance(context: Context): AppDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "wellnesshq_db"
                ).build().also { instance = it }
            }
    }
}
