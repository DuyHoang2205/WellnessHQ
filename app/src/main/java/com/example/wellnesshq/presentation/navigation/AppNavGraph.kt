package com.example.wellnesshq.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.wellnesshq.presentation.screen.geosense.GeoSense
import com.example.wellnesshq.presentation.screen.habithustle.HabitHustle
import com.example.wellnesshq.presentation.screen.moodomatic.MoodOMatic
import com.example.wellnesshq.presentation.screen.peptalkcentral.PepTalkCentral
import com.example.wellnesshq.presentation.screen.wellnesshq.WellnessHQ

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "launchpad") {
        composable("launchpad") {
            WellnessHQ(navController = navController)
        }
        composable("hustle") {
            HabitHustle(navController = navController)
        }
        composable("vibe") {
            MoodOMatic(navController = navController)
        }
        composable("pep") {
            PepTalkCentral(navController = navController)
        }
        composable("geo") {
            GeoSense(navController = navController)
        }
    }
}
