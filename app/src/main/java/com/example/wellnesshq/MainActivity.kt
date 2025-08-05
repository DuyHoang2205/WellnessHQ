package com.example.wellnesshq

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wellnesshq.ui.theme.WellnessHQTheme
import com.example.wellnesshq.presentation.screen.launchpad.LaunchPad
import com.example.wellnesshq.presentation.screen.wellnesshq.WellnessHQ
import com.example.wellnesshq.presentation.screen.habithustle.HabitHustle
import com.example.wellnesshq.presentation.screen.moodomatic.MoodOMatic
import com.example.wellnesshq.presentation.screen.peptalkcentral.PepTalkCentral

@Composable
fun WellnessHQApp() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "launchpad") {
        composable("launchpad") { LaunchPad(navController) }
        composable("hub")       { WellnessHQ(navController) }
        composable("hustle")    { HabitHustle(navController) }
        composable("vibe")      { MoodOMatic(navController) }
        composable("pep")       { PepTalkCentral(navController) }
    }
}
