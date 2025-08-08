package com.example.wellnesshq.presentation.screen.geosense

import android.location.Location
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wellnesshq.domain.location.LocationClient
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GeoSenseViewModel @Inject constructor(
    private val locationClient: LocationClient
) : ViewModel() {

    private val _loc = MutableStateFlow<Location?>(null)
    val loc: StateFlow<Location?> = _loc

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    fun fetchLocation() {
        viewModelScope.launch {
            _loading.value = true
            _loc.value = locationClient.getLastKnownLocation()
            _loading.value = false
        }
    }
}
