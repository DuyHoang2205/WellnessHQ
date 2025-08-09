package com.example.wellnesshq.presentation.screen.wellnesshq

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class WellnessHQViewModel @Inject constructor() : ViewModel() {
    private val _title = MutableStateFlow("Wellness HQ")
    val title: StateFlow<String> = _title
}
