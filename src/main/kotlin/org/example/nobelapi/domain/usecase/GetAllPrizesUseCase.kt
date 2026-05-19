package org.example.nobelapi.domain.usecase

import org.example.nobelapi.domain.model.NobelPrize
import org.example.nobelapi.domain.repository.NobelPrizeRepository

class GetAllPrizesUseCase(private val repository: NobelPrizeRepository) {
    fun execute(): List<NobelPrize> = repository.getAllPrizes()
}