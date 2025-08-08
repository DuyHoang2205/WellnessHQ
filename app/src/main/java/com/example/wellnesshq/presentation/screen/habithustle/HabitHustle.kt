package com.example.wellnesshq.presentation.screen.habithustle

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.text.style.TextDecoration
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController


@Composable
fun HabitHustle(navController: NavHostController, viewModel: HabitHustleViewModel = hiltViewModel()) {
    val habits by viewModel.habits.collectAsState()
    var newHabit by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text("💧 Habit Hustle", fontSize = 28.sp)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = newHabit,
            onValueChange = { newHabit = it },
            label = { Text("New habit") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        Button(
            onClick = {
                viewModel.addNewHabit(newHabit)
                newHabit = ""
            },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Add")
        }

        Spacer(Modifier.height(24.dp))
        Text("Today's Habits", fontSize = 20.sp)
        Spacer(Modifier.height(8.dp))

        if (habits.isEmpty()) {
            Text("No habits yet. Add one above!", fontSize = 16.sp)
        } else {
            LazyColumn {
                items(habits) { habit ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = habit.isCompleted,
                            onCheckedChange = { viewModel.toggleHabit(habit) }
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = habit.name,
                            fontSize = 18.sp,
                            style = if (habit.isCompleted) MaterialTheme.typography.bodyMedium.copy(textDecoration = TextDecoration.LineThrough) else MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}