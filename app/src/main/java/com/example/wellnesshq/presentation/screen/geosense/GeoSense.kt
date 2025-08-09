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
import androidx.navigation.NavController
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack



@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("MissingPermission")
@Composable
fun GeoSense(
    navController: NavController,
    viewModel: GeoSenseViewModel = hiltViewModel()
) {
    val location by viewModel.loc.collectAsState()
    val loading by viewModel.loading.collectAsState()

    LaunchedEffect(Unit) { viewModel.fetchLocation() }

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
        Column(
            Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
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
                else -> Text(
                    "Location not available",
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}
