package org.example.nobelapi.domain.repository

import org.example.nobelapi.domain.model.Laureate
import org.example.nobelapi.domain.model.NobelPrize

interface PrizeRepository {

    suspend fun getAll(): List<NobelPrize>

    suspend fun findByYearAndCategory(
        year: String,
        category: String
    ): NobelPrize?

    suspend fun getLaureatesByPrize(
        year: String,
        category: String
    ): List<Laureate>?

    suspend fun saveAll(
        prizes: List<NobelPrize>
    )

    suspend fun findById(
        id: Int
    ): NobelPrize?
}