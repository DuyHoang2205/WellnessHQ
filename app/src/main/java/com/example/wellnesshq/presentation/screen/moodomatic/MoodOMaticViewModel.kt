package com.example.wellnesshq.presentation.screen.moodomatic

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wellnesshq.domain.model.MoodEntry
import com.example.wellnesshq.domain.usecase.AddMoodUseCase
import com.example.wellnesshq.domain.usecase.GetAllMoodsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class MoodOMaticViewModel @Inject constructor(
    private val getAll: GetAllMoodsUseCase,
    private val addMood: AddMoodUseCase
) : ViewModel() {

    private val _entries = MutableStateFlow<List<MoodEntry>>(emptyList())
    val entries: StateFlow<List<MoodEntry>> = _entries

    private val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _entries.value = getAll()
        }
    }

    fun add(mood: String, note: String) {
        val timestamp = formatter.format(Date())
        viewModelScope.launch {
            addMood(MoodEntry(mood = mood, note = note, date = timestamp))
            load()
        }
    }
}
