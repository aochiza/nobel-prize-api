package org.example.nobelapi.domain.usecase.prize

import org.example.nobelapi.domain.model.NobelPrize
import org.example.nobelapi.domain.repository.PrizeRepository

class GetAllPrizesUseCase(
    private val prizeRepository: PrizeRepository
) {

    suspend fun execute(): List<NobelPrize> {
        return prizeRepository.getAll()
    }
}