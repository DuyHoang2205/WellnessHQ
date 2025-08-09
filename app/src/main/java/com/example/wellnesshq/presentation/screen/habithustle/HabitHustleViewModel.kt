package com.example.wellnesshq.presentation.screen.habithustle

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wellnesshq.domain.model.Habit
import com.example.wellnesshq.domain.usecase.AddHabitUseCase
import com.example.wellnesshq.domain.usecase.DeleteHabitUseCase
import com.example.wellnesshq.domain.usecase.GetHabitsUseCase
import com.example.wellnesshq.domain.usecase.ToggleHabitCompleteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

@HiltViewModel
class HabitHustleViewModel @Inject constructor(
    private val getHabits: GetHabitsUseCase,
    private val addHabit: AddHabitUseCase,
    private val toggleComplete: ToggleHabitCompleteUseCase,
    private val deleteHabit: DeleteHabitUseCase
) : ViewModel() {

    private val _habits = MutableStateFlow<List<Habit>>(emptyList())
    val habits: StateFlow<List<Habit>> = _habits

    private val today: String
        get() = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())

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

    fun removeHabit(habit: Habit) = viewModelScope.launch { // ✅
        deleteHabit(habit)
        loadHabits()
    }
}
