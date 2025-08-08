package com.example.wellnesshq.di

import android.content.Context
import com.example.wellnesshq.data.location.LocationClientImpl
import com.example.wellnesshq.domain.location.LocationClient
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class LocationModule {

    @Binds
    @Singleton
    abstract fun bindLocationClient(
        impl: LocationClientImpl
    ): LocationClient
}
