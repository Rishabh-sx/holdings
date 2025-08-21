package com.example.holdings.domain.model

data class Portfolio(
    val holdings: List<Holding>,
    val currentValue: Double,
    val totalInvestment: Double,
    val totalPnl: Double,
    val todaysPnl: Double
)
