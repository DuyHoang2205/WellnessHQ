package com.example.wellnesshq.presentation.screen.peptalkcentral

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wellnesshq.domain.model.Quote
import com.example.wellnesshq.domain.usecase.GetQuotesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PepTalkCentralViewModel @Inject constructor(
    private val getQuotesUseCase: GetQuotesUseCase
) : ViewModel() {

    private val _quotes = MutableStateFlow<List<Quote>>(emptyList())
    val quotes: StateFlow<List<Quote>> = _quotes

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        fetch()
    }

    fun fetch() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                _quotes.value = getQuotesUseCase()
            } catch (e: Exception) {
                _error.value = e.message ?: "Something went wrong"
                _quotes.value = listOf( // offline fallback
                    Quote("Keep going. Everything you need will come at the perfect time.", "Unknown"),
                    Quote("Small steps every day.", "Unknown"),
                    Quote("You’ve got this.", "Coach Duy"),
                    Quote("An apple a day keeps the doctor at bay", "Some random doctor")
                )
            } finally {
                _loading.value = false
            }
        }
    }
}
