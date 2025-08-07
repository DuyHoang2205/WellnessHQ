package com.example.wellnesshq.presentation.screen.peptalkcentral

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wellnesshq.domain.model.Quote
import com.example.wellnesshq.domain.repository.QuoteRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

@HiltViewModel
class PepTalkCentralViewModel @Inject constructor(
    private val getQuotesUseCase: GetQuotesUseCase
) : ViewModel() {

    private val _quotes = mutableStateOf<List<Quote>>(emptyList())
    val quotes: State<List<Quote>> = _quotes

    init {
        viewModelScope.launch {
            _quotes.value = getQuotesUseCase()
        }
    }
}