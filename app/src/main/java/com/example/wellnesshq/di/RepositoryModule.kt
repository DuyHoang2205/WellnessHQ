package com.example.wellnesshq.di

import com.example.wellnesshq.domain.repository.HabitRepository
import com.example.wellnesshq.domain.repository.MoodRepository
import com.example.wellnesshq.domain.repository.QuoteRepository
import com.example.wellnesshq.data.repository.HabitRepositoryImpl
import com.example.wellnesshq.data.repository.MoodRepositoryImpl
import com.example.wellnesshq.data.repository.QuoteRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindHabitRepository(
        impl: HabitRepositoryImpl
    ): HabitRepository

    @Binds
    @Singleton
    abstract fun bindMoodRepository(
        impl: MoodRepositoryImpl
    ): MoodRepository

    @Binds
    @Singleton
    abstract fun bindQuoteRepository(
        impl: QuoteRepositoryImpl
    ): QuoteRepository
}
