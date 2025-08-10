package com.example.wellnesshq.di

import com.example.wellnesshq.domain.repository.HabitRepository
import com.example.wellnesshq.domain.repository.MoodRepository
import com.example.wellnesshq.domain.repository.QuoteRepository
import com.example.wellnesshq.domain.usecase.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    // Mood
    @Provides @Singleton
    fun provideAddMood(repo: MoodRepository) = AddMoodUseCase(repo)

    @Provides @Singleton
    fun provideGetMoodsByDate(repo: MoodRepository) = GetMoodsByDateUseCase(repo)

    // Habit
    @Provides @Singleton
    fun provideAddHabit(repo: HabitRepository) = AddHabitUseCase(repo)

    @Provides @Singleton
    fun provideGetHabits(repo: HabitRepository) = GetHabitsUseCase(repo)

    @Provides @Singleton
    fun provideToggleHabit(repo: HabitRepository) = ToggleHabitCompleteUseCase(repo)

    @Provides @Singleton
    fun provideDeleteHabit(repo: HabitRepository) = DeleteHabitUseCase(repo)

    // Quotes (constructor-injected already, but provided for symmetry)
    @Provides @Singleton
    fun provideGetQuotes(repo: QuoteRepository) = GetQuotesUseCase(repo)

    @Provides @Singleton
    fun provideDeleteMood(repo: MoodRepository) = DeleteMoodUseCase(repo)
}
