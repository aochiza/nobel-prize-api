package org.example.nobelapi.domain.repository

import org.example.nobelapi.domain.model.Laureate
import org.example.nobelapi.domain.model.NobelPrize

interface NobelPrizeRepository {
    fun getAllPrizes(): List<NobelPrize>
    fun getPrizeByYearAndCategory(year: String, category: String): NobelPrize?
    fun getLaureatesByPrize(year: String, category: String): List<Laureate>?
}