package com.example.wellnesshq.presentation.screen.peptalkcentral

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wellnesshq.data.remote.api.RetrofitInstance
import com.example.wellnesshq.data.repository.QuoteRepositoryImpl
import com.example.wellnesshq.domain.model.Quote
import com.example.wellnesshq.domain.usecase.GetQuotesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PepTalkCentralViewModel : ViewModel() {
    private val repo = QuoteRepositoryImpl(RetrofitInstance.api)
    private val getQuotes = GetQuotesUseCase(repo)

    private val _quotes = MutableStateFlow<List<Quote>>(emptyList())
    val quotes: StateFlow<List<Quote>> = _quotes

    private val _loading = MutableStateFlow(true)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init { fetch() }

    fun fetch() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                _quotes.value = getQuotes()
            } catch (t: Throwable) {
                _error.value = t.message
            } finally {
                _loading.value = false
            }
        }
    }
}