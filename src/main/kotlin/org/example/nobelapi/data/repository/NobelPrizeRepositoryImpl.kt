package org.example.nobelapi.data.repository

import org.example.nobelapi.domain.model.Laureate
import org.example.nobelapi.domain.model.NobelPrize
import org.example.nobelapi.domain.repository.NobelPrizeRepository

class NobelPrizeRepositoryImpl(
    private val prizes: List<NobelPrize>
) : NobelPrizeRepository {

    override fun getAllPrizes(): List<NobelPrize> = prizes

    override fun getPrizeByYearAndCategory(year: String, category: String): NobelPrize? {
        return prizes.find { it.year == year && it.category == category }
    }

    override fun getLaureatesByPrize(year: String, category: String): List<Laureate>? {
        return prizes.find { it.year == year && it.category == category }?.laureates
    }
}