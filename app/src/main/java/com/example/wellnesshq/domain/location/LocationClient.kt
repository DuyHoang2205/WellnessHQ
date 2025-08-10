package com.example.wellnesshq.domain.location

import android.location.Location
import kotlinx.coroutines.flow.Flow

interface LocationClient {
    suspend fun getLastKnownLocation(): Location?
    fun locationUpdates(intervalMillis: Long = 3_000L): Flow<Location>
}