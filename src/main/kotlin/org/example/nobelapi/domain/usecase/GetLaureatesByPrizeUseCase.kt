package org.example.nobelapi.domain.usecase

import org.example.nobelapi.domain.model.Laureate
import org.example.nobelapi.domain.repository.NobelPrizeRepository

class GetLaureatesByPrizeUseCase(private val repository: NobelPrizeRepository) {
    fun execute(year: String, category: String): List<Laureate>? =
        repository.getLaureatesByPrize(year, category)
}