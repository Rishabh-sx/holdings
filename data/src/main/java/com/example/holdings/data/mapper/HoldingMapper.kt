package com.example.holdings.data.mapper

import com.example.holdings.data.local.HoldingEntity
import com.example.holdings.data.remote.HoldingDto
import com.example.holdings.domain.model.Holding

fun HoldingDto.toEntity() = HoldingEntity(symbol, quantity, ltp, avgPrice, close)
fun HoldingEntity.toDomain() = Holding(symbol, quantity, ltp, avgPrice, close)
