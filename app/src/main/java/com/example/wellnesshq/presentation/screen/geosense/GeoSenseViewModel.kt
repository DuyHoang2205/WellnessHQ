package com.example.wellnesshq.presentation.screen.geosense

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import android.location.Location

class GeoSenseViewModel(application: Application) : AndroidViewModel(application) {
    private val fusedClient = LocationServices.getFusedLocationProviderClient(application)
    private val _loc = MutableStateFlow<Location?>(null)
    val loc: StateFlow<Location?> = _loc

    fun fetchLocation() {
        viewModelScope.launch {
            try {
                val location = fusedClient.lastLocation
                    location.addOnSuccessListener { loc ->
                    _loc.value = loc
                }
            } catch (e: SecurityException) {
                // handle permission not granted
            }
        }
    }
}