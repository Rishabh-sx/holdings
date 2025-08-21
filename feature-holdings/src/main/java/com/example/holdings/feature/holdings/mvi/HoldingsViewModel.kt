package com.example.holdings.feature.holdings.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.holdings.domain.repo.HoldingsRepository
import com.example.holdings.domain.usecase.ObservePortfolioUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HoldingsViewModel @Inject constructor(
    private val observePortfolio: ObservePortfolioUseCase,
    private val repo: HoldingsRepository
) : ViewModel() {

    private val _state = MutableStateFlow(HoldingsState())
    val state: StateFlow<HoldingsState> = _state.asStateFlow()

    private val _effect = Channel<HoldingsEffect>(Channel.BUFFERED)
    val effect: Flow<HoldingsEffect> = _effect.receiveAsFlow()

    fun dispatch(intent: HoldingsIntent) {
        when (intent) {
            HoldingsIntent.Load -> load()
            HoldingsIntent.Refresh -> refresh()
            HoldingsIntent.ToggleSummary -> _state.update { it.copy(isSummaryExpanded = !it.isSummaryExpanded) }
            is HoldingsIntent.Retry -> load()
        }
    }

    private fun load() {
        if (_state.value.portfolio == null) {
            _state.update { it.copy(isLoading = true, error = null) }
        }
        viewModelScope.launch {
            observePortfolio()
                .catch { e -> _state.update { it.copy(isLoading = false, error = e.message ?: "Unknown error") } }
                .collect { portfolio ->
                    _state.update { it.copy(isLoading = false, error = null, portfolio = portfolio) }
                }
        }
        viewModelScope.launch {
            runCatching { repo.refresh() }.onFailure { /* ignore, keep cached */ }
        }
    }

    private fun refresh() {
        viewModelScope.launch {
            _state.update { it.copy(isRefreshing = true) }
            runCatching { repo.refresh() }
                .onFailure { e -> _effect.send(HoldingsEffect.Toast(e.message ?: "Refresh failed")) }
            _state.update { it.copy(isRefreshing = false) }
        }
    }
}
