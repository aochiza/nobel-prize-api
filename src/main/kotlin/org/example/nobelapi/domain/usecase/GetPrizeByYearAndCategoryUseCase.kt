package org.example.nobelapi.domain.usecase

import org.example.nobelapi.domain.model.NobelPrize
import org.example.nobelapi.domain.repository.NobelPrizeRepository

class GetPrizeByYearAndCategoryUseCase(private val repository: NobelPrizeRepository) {
    fun execute(year: String, category: String): NobelPrize? =
        repository.getPrizeByYearAndCategory(year, category)
}