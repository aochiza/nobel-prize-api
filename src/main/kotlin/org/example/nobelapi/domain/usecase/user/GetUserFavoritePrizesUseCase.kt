package org.example.nobelapi.domain.usecase.user

import org.example.nobelapi.domain.model.NobelPrize
import org.example.nobelapi.domain.repository.UserPrizeRepository

class GetUserFavoritePrizesUseCase(
    private val userPrizeRepository: UserPrizeRepository
) {

    suspend fun execute(
        userId: Int
    ): List<NobelPrize> {

        return userPrizeRepository.getUserFavorites(
            userId
        )
    }
}