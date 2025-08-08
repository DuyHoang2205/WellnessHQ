package com.example.wellnesshq.domain.location

import android.location.Location

interface LocationClient {
    suspend fun getLastKnownLocation(): Location?
}
