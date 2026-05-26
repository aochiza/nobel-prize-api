package org.example.nobelapi.domain.usecase.prize

import org.example.nobelapi.domain.repository.UserPrizeRepository

class RemoveFavoritePrizeUseCase(
    private val userPrizeRepository: UserPrizeRepository
) {

    suspend fun execute(
        userId: Int,
        prizeId: Int
    ) {
        userPrizeRepository.removeFavorite(
            userId,
            prizeId
        )
    }
}