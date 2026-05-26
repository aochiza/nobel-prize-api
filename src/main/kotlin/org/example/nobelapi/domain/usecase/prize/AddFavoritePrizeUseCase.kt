package org.example.nobelapi.domain.usecase.prize

import org.example.nobelapi.domain.repository.PrizeRepository
import org.example.nobelapi.domain.repository.UserPrizeRepository

class AddFavoritePrizeUseCase(
    private val userPrizeRepository: UserPrizeRepository,
    private val prizeRepository: PrizeRepository
) {
    suspend fun execute(userId: Int, prizeId: Int): Boolean {
        val prize = prizeRepository.findById(prizeId)
        return if (prize != null) {
            userPrizeRepository.addFavorite(userId, prizeId)
            true
        } else false
    }
}