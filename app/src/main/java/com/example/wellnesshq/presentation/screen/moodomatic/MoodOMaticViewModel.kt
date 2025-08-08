package com.example.wellnesshq.presentation.screen.moodomatic

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wellnesshq.domain.model.MoodEntry
import com.example.wellnesshq.domain.usecase.AddMoodUseCase
import com.example.wellnesshq.domain.usecase.GetMoodsByDateUseCase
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
    private val getAll: GetMoodsByDateUseCase,
    private val addMood: AddMoodUseCase
) : ViewModel() {

    private val _entries = MutableStateFlow<List<MoodEntry>>(emptyList())
    val entries: StateFlow<List<MoodEntry>> = _entries

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _success = MutableStateFlow<Boolean?>(null)
    val success: StateFlow<Boolean?> = _success

    private val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                _entries.value = getAll(formatter.format(Date()))
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }

    fun add(mood: String, note: String) {
        val timestamp = formatter.format(Date())
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            _success.value = null
            try {
                addMood(MoodEntry(mood = mood, note = note, date = timestamp))
                load()
                _success.value = true
            } catch (e: Exception) {
                _error.value = e.message
                _success.value = false
            } finally {
                _loading.value = false
            }
        }
    }
}
