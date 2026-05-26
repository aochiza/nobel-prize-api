package org.example.nobelapi.data.repository

import org.example.nobelapi.data.database.DatabaseFactory
import org.example.nobelapi.data.database.tables.PrizeTable
import org.example.nobelapi.data.database.tables.UserPrizeTable
import org.example.nobelapi.domain.model.NobelPrize
import org.example.nobelapi.domain.repository.UserPrizeRepository
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.and
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.select
import org.jetbrains.exposed.sql.selectAll

class UserPrizeRepositoryImpl : UserPrizeRepository {

    override suspend fun addFavorite(
        userId: Int,
        prizeId: Int
    ): Boolean = DatabaseFactory.dbQuery {

        val insertedRows =
            UserPrizeTable.insert {
                it[UserPrizeTable.userId] = userId
                it[UserPrizeTable.prizeId] = prizeId
            }.insertedCount

        insertedRows > 0
    }

    override suspend fun removeFavorite(
        userId: Int,
        prizeId: Int
    ) {
        DatabaseFactory.dbQuery {
            UserPrizeTable.deleteWhere {
                (UserPrizeTable.userId eq userId) and
                        (UserPrizeTable.prizeId eq prizeId)
            }
        }
    }

    override suspend fun getUserFavorites(
        userId: Int
    ): List<NobelPrize> = DatabaseFactory.dbQuery {

        UserPrizeTable
            .innerJoin(PrizeTable)
            .selectAll().where {
                UserPrizeTable.userId eq userId
            }
            .map { row ->
                NobelPrize(
                    id = row[PrizeTable.id],
                    year = row[PrizeTable.awardYear],
                    category = row[PrizeTable.category],
                    laureates = emptyList()
                )
            }
    }

    override suspend fun isFavorite(
        userId: Int,
        prizeId: Int
    ): Boolean = DatabaseFactory.dbQuery {

        UserPrizeTable
            .selectAll().where {
                (UserPrizeTable.userId eq userId) and
                        (UserPrizeTable.prizeId eq prizeId)
            }
            .any()
    }
}