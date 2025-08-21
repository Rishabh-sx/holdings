package com.example.holdings.feature.holdings.mvi

import com.example.holdings.domain.model.Portfolio

sealed interface HoldingsIntent {
    data object Load : HoldingsIntent
    data object Refresh : HoldingsIntent
    data object ToggleSummary : HoldingsIntent
    data class Retry(val reason: String? = null) : HoldingsIntent
}

data class HoldingsState(
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val isSummaryExpanded: Boolean = true,
    val portfolio: Portfolio? = null,
    val error: String? = null
)

sealed interface HoldingsEffect {
    data class Toast(val message: String) : HoldingsEffect
}
