package com.example.wellnesshq.presentation.screen.moodomatic

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wellnesshq.domain.model.MoodEntry
import com.example.wellnesshq.domain.usecase.AddMoodUseCase
import com.example.wellnesshq.domain.usecase.GetAllMoodsUseCase
import com.example.wellnesshq.domain.usecase.GetMoodsByDateUseCase
import com.example.wellnesshq.domain.usecase.DeleteMoodUseCase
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
    private val getAllMoods: GetAllMoodsUseCase,
    private val getByDate: GetMoodsByDateUseCase,
    private val addMood: AddMoodUseCase,
    private val deleteMood: DeleteMoodUseCase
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
        loadAll()  //  start by loading everything for the bubble + log
    }

    fun loadAll() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                _entries.value = getAllMoods()
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }

    // Optional if you still need “today only”
    fun loadToday() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                _entries.value = getByDate(formatter.format(Date()))
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }

    fun add(mood: String, note: String) {
        val date = formatter.format(Date())

        // ✅ Choose a stored ARGB color (as Long) for this emoji (no Compose dependency here)
        val colorMap: Map<String, Long> = mapOf(
            "😊" to 0xFF81C784, // green
            "😔" to 0xFF90CAF9, // blue
            "😡" to 0xFFE57373, // red
            "😱" to 0xFFFFB74D, // orange
            "🤗" to 0xFFBA68C8  // purple
        ).mapValues { it.value.toLong() }

        val color = colorMap[mood] ?: 0xFF9E9E9E.toLong() // default grey

        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            _success.value = null
            try {
                addMood(
                    MoodEntry(
                        mood = mood,
                        note = note,
                        date = date,
                        color = color
                    )
                )
                loadAll()
                _success.value = true
            } catch (e: Exception) {
                _error.value = e.message
                _success.value = false
            } finally {
                _loading.value = false
            }
        }
    }
    fun delete(id: Int) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                deleteMood(id)
                loadAll() // refresh list
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }
}
