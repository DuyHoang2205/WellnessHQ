package com.example.wellnesshq.presentation.screen.launchpad

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun LaunchPad(navController: NavController) {
    LaunchedEffect(Unit) {
        delay(2000)
        navController.navigate("hub") {
            popUpTo("launchpad") { inclusive = true }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "🚀 Welcome to WellnessHQ!", fontSize = 24.sp)
    }
}
