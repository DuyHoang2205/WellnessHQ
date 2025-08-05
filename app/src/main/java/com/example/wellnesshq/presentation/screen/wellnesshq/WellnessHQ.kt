package com.example.wellnesshq.presentation.screen.wellnesshq

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.wellnesshq.presentation.ui.components.MemeCardButton

@Composable
fun WellnessHQ(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🏠 Wellness HQ", fontSize = 28.sp)
        Spacer(Modifier.height(16.dp))

        MemeCardButton("💧 Habit Hustle")     { navController.navigate("hustle") }
        MemeCardButton("😊 Mood-o-Matic")    { navController.navigate("vibe") }
        MemeCardButton("💬 PepTalk Central") { navController.navigate("pep") }
    }
}
