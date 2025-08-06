package com.example.wellnesshq.presentation.screen.moodomatic

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.wellnesshq.data.local.db.AppDatabase
import com.example.wellnesshq.data.repository.MoodRepositoryImpl
import com.example.wellnesshq.domain.model.MoodEntry
import com.example.wellnesshq.domain.usecase.AddMoodUseCase
import com.example.wellnesshq.domain.usecase.GetAllMoodsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class MoodOMaticViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getInstance(application).moodDao()
    private val repository = MoodRepositoryImpl(dao)
    private val getAll = GetAllMoodsUseCase(repository)
    private val addMood = AddMoodUseCase(repository)

    private val _entries = MutableStateFlow<List<MoodEntry>>(emptyList())
    val entries: StateFlow<List<MoodEntry>> = _entries

    private val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

    init { load() }

    fun load() {
        viewModelScope.launch { _entries.value = getAll() }
    }

    fun add(mood: String, note: String) {
        val timestamp = LocalDate.now().format(formatter)
        viewModelScope.launch {
            addMood(MoodEntry(mood = mood, note = note, date = timestamp))
            load()
        }
    }
}
