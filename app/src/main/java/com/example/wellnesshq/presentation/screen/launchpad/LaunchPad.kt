// app/src/main/java/com/example/wellnesshq/presentation/screen/launchpad/LaunchPad.kt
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
import com.example.wellnesshq.presentation.navigation.Screen
import kotlinx.coroutines.delay

@Composable
fun LaunchPad(navController: NavController) {
    LaunchedEffect(Unit) {
        delay(1200)
        navController.navigate(Screen.Hub.route) {
            popUpTo(Screen.LaunchPad.route) { inclusive = true }
        }
    }
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("🚀 Welcome to WellnessHQ!", fontSize = 24.sp)
    }
}
