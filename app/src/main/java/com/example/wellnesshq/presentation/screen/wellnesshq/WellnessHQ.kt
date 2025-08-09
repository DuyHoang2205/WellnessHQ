package com.example.wellnesshq.presentation.screen.wellnesshq

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.wellnesshq.presentation.navigation.Screen
import com.example.wellnesshq.ui.components.MemeCardButton

@Composable
fun WellnessHQ(
    navController: NavController,
    viewModel: WellnessHQViewModel = hiltViewModel()
) {
    val title by viewModel.title.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🏠 $title", fontSize = 28.sp)
        Spacer(Modifier.height(16.dp))

        MemeCardButton("💧 Habit Hustle")     { navController.navigate(Screen.Hustle.route) }
        MemeCardButton("😊 Mood-o-Matic")    { navController.navigate(Screen.Vibe.route) }
        MemeCardButton("💬 PepTalk Central") { navController.navigate(Screen.Pep.route) }
    }
}
