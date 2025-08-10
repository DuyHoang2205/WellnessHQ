package com.example.wellnesshq.presentation.screen.moodomatic

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.wellnesshq.domain.model.MoodEntry

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoodOMatic(
    navController: NavController,
    viewModel: MoodOMaticViewModel = hiltViewModel()
) {
    val entries by viewModel.entries.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val error by viewModel.error.collectAsState()
    val success by viewModel.success.collectAsState()
    val colors = entries.map { Color(it.color) }

    var selectedMood by remember { mutableStateOf<String?>(null) }
    var note by remember { mutableStateOf("") }
    val emojis = listOf("😊", "😔", "😡", "😱", "🤗")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("😊 Mood-o-Matic") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(24.dp)
        ) {
            Spacer(Modifier.height(12.dp))
            if (entries.isNotEmpty()) {
                val colorMap = mapOf(
                    "😊" to Color(0xFF81C784), // happy → green
                    "😔" to Color(0xFF90CAF9), // sad → blue
                    "😡" to Color(0xFFE57373), // angry → red
                    "😱" to Color(0xFFFFB74D), // anxious → orange
                    "🤗" to Color(0xFFBA68C8)  // calm/affection → purple
                )
                val colors = entries.map { colorMap[it.mood] ?: MaterialTheme.colorScheme.primary }
                // simple average mix
                val mixed = colors.fold(Color.Transparent) { acc, c ->
                    if (acc == Color.Transparent) c else Color(
                        red = ((acc.red + c.red) / 2f),
                        green = ((acc.green + c.green) / 2f),
                        blue = ((acc.blue + c.blue) / 2f),
                        alpha = 1f
                    )
                }
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(mixed)
                        .align(Alignment.CenterHorizontally)
                )
                Spacer(Modifier.height(16.dp))
            }
            if (loading) LinearProgressIndicator(Modifier.fillMaxWidth())
            if (error != null) { Text("Error: $error", color = MaterialTheme.colorScheme.error); Spacer(Modifier.height(8.dp)) }
            if (success == true) { Text("✅ Mood logged!", color = Color(0xFF4CAF50)); Spacer(Modifier.height(8.dp)) }

            Text("Select your mood:", fontSize = 18.sp)
            Row(Modifier.padding(vertical = 8.dp)) {
                emojis.forEach { emoji ->
                    Text(
                        text = emoji,
                        fontSize = 32.sp,
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable { selectedMood = emoji }
                            .border(
                                width = if (selectedMood == emoji) 2.dp else 0.dp,
                                color = MaterialTheme.colorScheme.primary,
                                shape = MaterialTheme.shapes.small
                            )
                    )
                }
            }

            OutlinedTextField(
                value = note,
                onValueChange = { note = it },
                label = { Text("Add a note (optional)") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = {
                    selectedMood?.let {
                        viewModel.add(it, note)
                        selectedMood = null
                        note = ""
                    }
                },
                enabled = selectedMood != null && !loading,
                modifier = Modifier.align(Alignment.End)
            ) { Text("Log Mood") }

            Spacer(Modifier.height(24.dp))
            Text("Mood Log", fontSize = 20.sp)
            Spacer(Modifier.height(8.dp))

            if (entries.isEmpty()) {
                Text("No moods logged yet.", fontSize = 16.sp)
            } else {
                LazyColumn {
                    items(entries) { entry ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(text = entry.mood, fontSize = 24.sp)
                                Spacer(Modifier.width(12.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(text = entry.note.ifBlank { "No note" })
                                    Text(text = entry.date, style = MaterialTheme.typography.bodySmall)
                                }
                                IconButton(onClick = { viewModel.delete(entry.id) }) {
                                    Icon(Icons.Filled.Delete, contentDescription = "Delete mood")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
