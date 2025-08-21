package com.example.holdings.data.repo

import com.example.holdings.data.local.HoldingsDao
import com.example.holdings.data.mapper.toDomain
import com.example.holdings.data.mapper.toEntity
import com.example.holdings.data.remote.HoldingsApi
import com.example.holdings.domain.model.Holding
import com.example.holdings.domain.repo.HoldingsRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class HoldingsRepositoryImpl(
    private val api: HoldingsApi,
    private val dao: HoldingsDao,
    private val io: CoroutineDispatcher
) : HoldingsRepository {

    override fun observeHoldings(): Flow<List<Holding>> =
        dao.observeAll().map { list -> list.map { it.toDomain() } }

    override suspend fun refresh() = withContext(io) {
        val remote = api.getHoldings().data.list
        val entities = remote.map { it.toEntity() }
        dao.clearAll()
        dao.upsertAll(entities)
    }
}
