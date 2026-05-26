package org.example.nobelapi.domain.usecase.prize

import org.example.nobelapi.domain.model.Laureate
import org.example.nobelapi.domain.repository.PrizeRepository

class GetLaureatesByPrizeUseCase(
    private val prizeRepository: PrizeRepository
) {

    suspend fun execute(
        year: String,
        category: String
    ): List<Laureate>? {

        return prizeRepository.getLaureatesByPrize(
            year,
            category
        )
    }
}