package com.example.wellnesshq.di

import android.content.Context
import androidx.room.Room
import com.example.wellnesshq.data.local.db.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DbModule {
    @Provides @Singleton
    fun provideDb(@ApplicationContext ctx: Context): AppDatabase =
        Room.databaseBuilder(ctx, AppDatabase::class.java, "wellness.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideHabitDao(db: AppDatabase) = db.habitDao()
    @Provides fun provideMoodDao(db: AppDatabase) = db.moodDao()
    @Provides fun provideQuoteDao(db: AppDatabase) = db.quoteDao()
}