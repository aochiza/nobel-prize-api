package org.example.nobelapi.domain.repository

import org.example.nobelapi.domain.model.NobelPrize

interface UserPrizeRepository {

    suspend fun addFavorite(
        userId: Int,
        prizeId: Int
    ): Boolean

    suspend fun removeFavorite(
        userId: Int,
        prizeId: Int
    )

    suspend fun getUserFavorites(
        userId: Int
    ): List<NobelPrize>

    suspend fun isFavorite(
        userId: Int,
        prizeId: Int
    ): Boolean
}