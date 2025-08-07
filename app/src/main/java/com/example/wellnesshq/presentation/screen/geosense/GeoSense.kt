package com.example.wellnesshq.presentation.screen.geosense

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

@SuppressLint("MissingPermission")
@Composable
fun GeoSense(
    navController: NavController,
    viewModel: GeoSenseViewModel = viewModel()
) {
    val location = viewModel.loc.collectAsState().value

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

        if (location == null) {
            Text("Fetching location...", fontSize = 16.sp)
            Spacer(Modifier.height(8.dp))
            CircularProgressIndicator()
        } else {
            // now smart-cast works
            Text("Latitude: ${"%.5f".format(location.latitude)}", fontSize = 18.sp)
                Text("Longitude: ${"%.5f".format(location.longitude)}", fontSize = 18.sp)
                    Spacer(Modifier.height(12.dp))
                            Text("Take a quick walk around!", fontSize = 16.sp)
                }
                    }
                }