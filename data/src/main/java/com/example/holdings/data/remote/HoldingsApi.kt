package com.example.holdings.data.remote

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import retrofit2.http.GET

data class HoldingDto(
    val symbol: String,
    val quantity: Double,
    val ltp: Double,
    val avgPrice: Double,
    val close: Double
)

@JsonClass(generateAdapter = true)
data class HoldingsResponseDto(val data: HoldingsData)

@JsonClass(generateAdapter = true)
data class HoldingsData(
    @Json(name = "userHolding") val userHolding: List<HoldingDto>? = null,
    @Json(name = "holdings")   val holdings:   List<HoldingDto>? = null,
    @Json(name = "stocks")     val stocks:     List<HoldingDto>? = null
) {
    val list: List<HoldingDto> get() = userHolding ?: holdings ?: stocks ?: emptyList()
}

interface HoldingsApi {
    @GET(".")
    suspend fun getHoldings(): HoldingsResponseDto
}
