package com.example.wellnesshq

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.wellnesshq.presentation.screen.geosense.GeoSense
import com.example.wellnesshq.presentation.screen.habithustle.HabitHustle
import com.example.wellnesshq.presentation.screen.launchpad.LaunchPad
import com.example.wellnesshq.presentation.screen.moodomatic.MoodOMatic
import com.example.wellnesshq.presentation.screen.peptalkcentral.PepTalkCentral
import com.example.wellnesshq.presentation.screen.wellnesshq.WellnessHQ
import com.example.wellnesshq.ui.theme.WellnessHQTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WellnessHQTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    WellnessHQApp()
                }
            }
        }
    }
}

@Composable
fun WellnessHQApp() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "launchpad") {
        composable("launchpad") { LaunchPad(navController) }
        composable("hub")       { WellnessHQ(navController) }
        composable("hustle")    { HabitHustle(navController) }
        composable("vibe")      { MoodOMatic(navController) }
        composable("pep")       { PepTalkCentral(navController) }
        composable("geo")       { GeoSense(navController) }          // ← pass navController
    }
}