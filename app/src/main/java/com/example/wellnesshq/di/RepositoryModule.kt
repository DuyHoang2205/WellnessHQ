package com.example.wellnesshq.di

import com.example.wellnesshq.domain.repository.MoodRepository
import com.example.wellnesshq.domain.repository.MoodRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideMoodRepository(
        impl: MoodRepositoryImpl
    ): MoodRepository = impl
}
