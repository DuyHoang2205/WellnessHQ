package com.example.wellnesshq.presentation.navigation

sealed class Screen(val route: String) {
    object LaunchPad : Screen("launchpad")
    object Hub : Screen("hub")
    object Hustle : Screen("hustle")
    object Vibe : Screen("vibe")
    object Pep : Screen("pep")
    object Geo : Screen("geo")
}