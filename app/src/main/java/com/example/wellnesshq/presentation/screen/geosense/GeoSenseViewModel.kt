package com.example.wellnesshq.presentation.screen.geosense

import android.annotation.SuppressLint
import android.location.Location
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.location.FusedLocationProviderClient
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GeoSenseViewModel @Inject constructor(
    private val fusedClient: FusedLocationProviderClient
) : ViewModel() {

    private val _loc = MutableStateFlow<Location?>(null)
    val loc: StateFlow<Location?> = _loc

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    @SuppressLint("MissingPermission")
    fun fetchLocation() {
        _loading.value = true
        fusedClient.lastLocation.addOnSuccessListener { location ->
            _loc.value = location
            _loading.value = false
        }.addOnFailureListener {
            _loc.value = null
            _loading.value = false
        }
    }
}
