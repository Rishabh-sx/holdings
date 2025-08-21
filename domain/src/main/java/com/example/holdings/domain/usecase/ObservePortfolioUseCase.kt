package com.example.holdings.domain.usecase

import com.example.holdings.domain.model.Portfolio
import com.example.holdings.domain.repo.HoldingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ObservePortfolioUseCase @Inject constructor(
    private val repo: HoldingsRepository,
    private val calculatePortfolioUseCase: CalculatePortfolioUseCase
) {
    operator fun invoke(): Flow<Portfolio> =
        repo.observeHoldings().map { holdings -> calculatePortfolioUseCase(holdings) }
}
