package com.example.wellnesshq.presentation.screen.geosense

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import kotlinx.coroutines.launch                // <-- add this
import androidx.compose.runtime.rememberCoroutineScope // <-- add this

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("MissingPermission")
@Composable
fun GeoSense(
    navController: NavController,
    viewModel: GeoSenseViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val location by viewModel.loc.collectAsState()
    val scope = rememberCoroutineScope()       // <-- create a coroutine scope

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { res ->
        val ok = (res[Manifest.permission.ACCESS_FINE_LOCATION] == true) ||
                (res[Manifest.permission.ACCESS_COARSE_LOCATION] == true)
        if (ok) {
            viewModel.fetchLocation()
            viewModel.startLocationUpdates()
        }
    }

    LaunchedEffect(Unit) {
        val fine = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
        val coarse = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
        if (fine || coarse) {
            viewModel.fetchLocation()
            viewModel.startLocationUpdates()
        } else {
            permissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }
    DisposableEffect(Unit) { onDispose { viewModel.stopLocationUpdates() } }

    val cameraPositionState = rememberCameraPositionState {
        val latLng = location?.let { LatLng(it.latitude, it.longitude) } ?: LatLng(0.0, 0.0)
        position = CameraPosition.fromLatLngZoom(latLng, if (location != null) 15f else 1.5f)
    }

    // Recenter when a new location comes in (OK to call suspend here)
    LaunchedEffect(location) {
        location?.let {
            cameraPositionState.animate(
                update = CameraUpdateFactory.newLatLngZoom(LatLng(it.latitude, it.longitude), 15f),
                durationMs = 800
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("📍 GeoSense") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {

            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState,
                uiSettings = MapUiSettings(
                    zoomControlsEnabled = false,
                    myLocationButtonEnabled = false
                ),
                properties = MapProperties(isMyLocationEnabled = location != null)
            ) {
                location?.let {
                    val here = LatLng(it.latitude, it.longitude)
                    Marker(
                        state = MarkerState(position = here),
                        title = "You are here",
                        snippet = "${"%.5f".format(it.latitude)}, ${"%.5f".format(it.longitude)}"
                    )
                }
            }

            // Overlay with coords + actions
            Card(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f)
                )
            ) {
                Column(Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    val lat = location?.latitude?.let { "%.5f".format(it) } ?: "—"
                    val lng = location?.longitude?.let { "%.5f".format(it) } ?: "—"
                    Text("Lat: $lat  |  Lng: $lng", style = MaterialTheme.typography.bodyMedium)
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { viewModel.fetchLocation() }) { Text("Refresh") }
                        Button(onClick = {
                            val loc = location ?: return@Button
                            scope.launch {                       // <-- run suspend call in a coroutine
                                cameraPositionState.animate(
                                    update = CameraUpdateFactory.newLatLngZoom(
                                        LatLng(loc.latitude, loc.longitude), 15f
                                    ),
                                    durationMs = 600
                                )
                            }
                        }) { Text("Recenter") }
                    }
                }
            }
        }
    }
}
