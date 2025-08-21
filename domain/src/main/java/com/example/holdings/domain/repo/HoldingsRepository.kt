package com.example.holdings.domain.repo

import com.example.holdings.domain.model.Holding
import kotlinx.coroutines.flow.Flow

interface HoldingsRepository {
    fun observeHoldings(): Flow<List<Holding>>
    suspend fun refresh()
}
