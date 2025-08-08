package com.example.wellnesshq.presentation.screen.geosense

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController

@SuppressLint("MissingPermission")
@Composable
fun GeoSense(navController: NavHostController, viewModel: GeoSenseViewModel = hiltViewModel()) {
    val location by viewModel.loc.collectAsState()
    val loading by viewModel.loading.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.fetchLocation()
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("📍 GeoSense", fontSize = 28.sp)
        Spacer(Modifier.height(16.dp))

        when {
            loading -> {
                Text("Fetching location...", fontSize = 16.sp)
                Spacer(Modifier.height(8.dp))
                CircularProgressIndicator()
            }

            location != null -> {
                val loc = location!!
                Text("Latitude: %.5f".format(loc.latitude), fontSize = 18.sp)
                Text("Longitude: %.5f".format(loc.longitude), fontSize = 18.sp)
                Spacer(Modifier.height(12.dp))
                Text("Take a quick walk around!", fontSize = 16.sp)
            }

            else -> {
                Text(
                    "Location not available",
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}