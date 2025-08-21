package com.example.holdings.domain.usecase

import com.example.holdings.domain.model.Holding
import com.example.holdings.domain.model.Portfolio
import javax.inject.Inject

class CalculatePortfolioUseCase @Inject constructor() {
    operator fun invoke(holdings: List<Holding>): Portfolio {
        val currentValue = holdings.sumOf { it.ltp * it.quantity }
        val totalInvestment = holdings.sumOf { it.avgPrice * it.quantity }
        val totalPnl = currentValue - totalInvestment
        val todaysPnl = holdings.sumOf { (it.close - it.ltp) * it.quantity }
        return Portfolio(holdings, currentValue, totalInvestment, totalPnl, todaysPnl)
    }
}
