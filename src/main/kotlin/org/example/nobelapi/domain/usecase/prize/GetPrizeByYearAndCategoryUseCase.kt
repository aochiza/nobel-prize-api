package org.example.nobelapi.domain.usecase.prize

import org.example.nobelapi.domain.model.NobelPrize
import org.example.nobelapi.domain.repository.PrizeRepository

class GetPrizeByYearAndCategoryUseCase(
    private val prizeRepository: PrizeRepository
) {

    suspend fun execute(
        year: String,
        category: String
    ): NobelPrize? {

        return prizeRepository.findByYearAndCategory(
            year,
            category
        )
    }
}