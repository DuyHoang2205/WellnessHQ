package com.example.wellnesshq.presentation.screen.geosense

import android.Manifest
import android.annotation.SuppressLint
import android.location.Location
import android.os.Looper
import androidx.annotation.RequiresPermission
import androidx.lifecycle.ViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.Priority
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@HiltViewModel
class GeoSenseViewModel @Inject constructor(
    private val fused: FusedLocationProviderClient
) : ViewModel() {

    private val _loc = MutableStateFlow<Location?>(null)
    val loc: StateFlow<Location?> = _loc

    private var callback: LocationCallback? = null

    @RequiresPermission(
        anyOf = [
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ]
    )
    fun fetchLocation() {
        fused.lastLocation
            .addOnSuccessListener { last ->
                if (last != null) {
                    _loc.value = last
                } else {
                    // Fallback: actively fetch a fresh reading
                    fused.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
                        .addOnSuccessListener { _loc.value = it }
                        .addOnFailureListener { _loc.value = null }
                }
            }
            .addOnFailureListener { _loc.value = null }
    }

    @SuppressLint("MissingPermission")
    fun startLocationUpdates() {
        val req = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 5_000L)
            .setMinUpdateIntervalMillis(2_500L)
            .build()

        callback = object : LocationCallback() {
            override fun onLocationResult(res: LocationResult) {
                _loc.value = res.lastLocation
            }
        }
        fused.requestLocationUpdates(req, callback!!, Looper.getMainLooper())
    }

    fun stopLocationUpdates() {
        callback?.let { fused.removeLocationUpdates(it) }
        callback = null
    }

    override fun onCleared() {
        stopLocationUpdates()
        super.onCleared()
    }
}
