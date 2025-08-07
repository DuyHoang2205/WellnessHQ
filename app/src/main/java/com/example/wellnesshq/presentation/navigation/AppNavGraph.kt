package com.example.wellnesshq.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.wellnesshq.presentation.screen.geosense.GeoSense
import com.example.wellnesshq.presentation.screen.habithustle.HabitHustle
import com.example.wellnesshq.presentation.screen.launchpad.LaunchPad
import com.example.wellnesshq.presentation.screen.moodomatic.MoodOMatic
import com.example.wellnesshq.presentation.screen.peptalkcentral.PepTalkCentral
import com.example.wellnesshq.presentation.screen.wellnesshq.WellnessHQ

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.LaunchPad.route) {
        composable(Screen.LaunchPad.route) { LaunchPad(navController) }
        composable(Screen.Hub.route)       { WellnessHQ(navController) }
        composable(Screen.Hustle.route)    { HabitHustle(navController) }
        composable(Screen.Vibe.route)      { MoodOMatic(navController) }
        composable(Screen.Pep.route)       { PepTalkCentral(navController) }
        composable(Screen.Geo.route)       { GeoSense(navController) }
    }
}