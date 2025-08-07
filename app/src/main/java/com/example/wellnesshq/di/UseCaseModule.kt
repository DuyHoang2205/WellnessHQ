package com.example.wellnesshq.di

import com.example.wellnesshq.domain.repository.MoodRepository
import com.example.wellnesshq.domain.usecase.AddMoodUseCase
import com.example.wellnesshq.domain.usecase.GetMoodsByDateUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideAddMoodUseCase(
        repo: MoodRepository
    ): AddMoodUseCase = AddMoodUseCase(repo)

    @Provides
    @Singleton
    fun provideGetAllMoodsUseCase(
        repo: MoodRepository
    ): GetMoodsByDateUseCase = GetMoodsByDateUseCase(repo)
}
