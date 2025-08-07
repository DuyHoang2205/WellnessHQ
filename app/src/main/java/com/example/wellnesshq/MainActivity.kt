package com.example.wellnesshq

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.example.wellnesshq.presentation.navigation.AppNavGraph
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
    AppNavGraph(navController = navController)
}
