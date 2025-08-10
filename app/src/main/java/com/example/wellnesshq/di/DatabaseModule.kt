package com.example.wellnesshq.di

import android.content.Context
import androidx.room.Room
import com.example.wellnesshq.data.local.dao.HabitDao
import com.example.wellnesshq.data.local.dao.MoodDao
import com.example.wellnesshq.data.local.db.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "wellness.db").build()

    @Provides fun provideHabitDao(db: AppDatabase) = db.habitDao()
    @Provides fun provideMoodDao(db: AppDatabase) = db.moodDao()
    @Provides fun provideQuoteDao(db: AppDatabase) = db.quoteDao()
}
