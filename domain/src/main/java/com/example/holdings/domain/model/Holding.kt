package com.example.holdings.domain.model

data class Holding(
    val symbol: String,
    val quantity: Double,
    val ltp: Double,      // Last Traded Price
    val avgPrice: Double,
    val close: Double     // Previous close
)
