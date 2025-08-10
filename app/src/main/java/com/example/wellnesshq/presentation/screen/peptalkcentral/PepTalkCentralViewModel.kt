package com.example.wellnesshq.presentation.screen.peptalkcentral

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wellnesshq.domain.model.Quote
import com.example.wellnesshq.domain.usecase.GetQuotesUseCase
import com.example.wellnesshq.domain.usecase.RefreshQuotesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PepTalkCentralViewModel @Inject constructor(
    getQuotes: GetQuotesUseCase,
    private val refreshQuotes: RefreshQuotesUseCase
) : ViewModel() {

    private val _quotes = MutableStateFlow<List<Quote>>(emptyList())
    val quotes: StateFlow<List<Quote>> = _quotes

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        viewModelScope.launch {
            getQuotes().collect { _quotes.value = it }
        }
    }

    fun fetch() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try { refreshQuotes() } catch (e: Exception) {
                _error.value = e.message
            } finally { _loading.value = false }
        }
    }
}
