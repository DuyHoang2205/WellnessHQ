package com.example.wellnesshq.presentation.screen.moodomatic

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.wellnesshq.domain.model.MoodEntry

@Composable
fun MoodOMatic(navController: NavHostController, viewModel: MoodOMaticViewModel = hiltViewModel()) {
    val entries by viewModel.entries.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val error by viewModel.error.collectAsState()
    val success by viewModel.success.collectAsState()

    var selectedMood by remember { mutableStateOf<String?>(null) }
    var note by remember { mutableStateOf("") }

    val emojis = listOf("😊", "😔", "😡", "😱", "🤗")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text("😊 Mood-o-Matic", fontSize = 28.sp)
        Spacer(Modifier.height(16.dp))

        if (loading) {
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        }

        if (error != null) {
            Text("Error: $error", color = MaterialTheme.colorScheme.error)
            Spacer(Modifier.height(8.dp))
        }

        if (success == true) {
            Text("✅ Mood logged!", color = Color(0xFF4CAF50))
            Spacer(Modifier.height(8.dp))
        }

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
        ) {
            Text("Log Mood")
        }

        Spacer(Modifier.height(24.dp))
        Text("Mood Log", fontSize = 20.sp)
        Spacer(Modifier.height(8.dp))

        if (entries.isEmpty()) {
            Text("No moods logged yet.", fontSize = 16.sp)
        } else {
            LazyColumn {
                items(entries) { entry: MoodEntry ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(entry.mood, fontSize = 24.sp)
                            Spacer(Modifier.width(12.dp))
                            Column {
                                Text(
                                    entry.note.ifBlank { "No note" },
                                    fontSize = 16.sp
                                )
                                Text(
                                    entry.date,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}