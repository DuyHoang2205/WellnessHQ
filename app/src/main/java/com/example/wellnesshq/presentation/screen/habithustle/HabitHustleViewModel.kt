package com.example.wellnesshq.presentation.screen.habithustle

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.wellnesshq.data.local.db.AppDatabase
import com.example.wellnesshq.data.repository.HabitRepositoryImpl
import com.example.wellnesshq.domain.model.Habit
import com.example.wellnesshq.domain.usecase.AddHabitUseCase
import com.example.wellnesshq.domain.usecase.GetHabitsUseCase
import com.example.wellnesshq.domain.usecase.ToggleHabitCompleteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class HabitHustleViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getInstance(application).habitDao()
    private val repository = HabitRepositoryImpl(dao)
    private val getHabits = GetHabitsUseCase(repository)
    private val addHabit = AddHabitUseCase(repository)
    private val toggleComplete = ToggleHabitCompleteUseCase(repository)

    private val _habits = MutableStateFlow<List<Habit>>(emptyList())
    val habits: StateFlow<List<Habit>> = _habits

    private val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    private val today: String = LocalDate.now().format(formatter)

    init {
        loadHabits()
    }

    fun loadHabits() {
        viewModelScope.launch {
            _habits.value = getHabits(today)
        }
    }

    fun addNewHabit(name: String) {
        if (name.isBlank()) return
        val habit = Habit(name = name, isCompleted = false, date = today)
        viewModelScope.launch {
            addHabit(habit)
            loadHabits()
        }
    }

    fun toggleHabit(habit: Habit) {
        viewModelScope.launch {
            toggleComplete(habit)
            loadHabits()
        }
    }
}
