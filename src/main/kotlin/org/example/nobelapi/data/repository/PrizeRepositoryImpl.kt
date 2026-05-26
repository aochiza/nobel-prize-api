package org.example.nobelapi.data.repository

import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import org.example.nobelapi.data.database.DatabaseFactory
import org.example.nobelapi.data.database.tables.LaureateTable
import org.example.nobelapi.data.database.tables.PrizeTable
import org.example.nobelapi.domain.model.Laureate
import org.example.nobelapi.domain.model.NobelPrize
import org.example.nobelapi.domain.repository.PrizeRepository
import org.jetbrains.exposed.sql.*

class PrizeRepositoryImpl : PrizeRepository {

    override suspend fun getAll(): List<NobelPrize> =
        DatabaseFactory.dbQuery {

            PrizeTable
                .selectAll()
                .map { row ->

                    val prizeId = row[PrizeTable.id]

                    val laureates = LaureateTable
                        .selectAll().where { LaureateTable.prizeId eq prizeId }
                        .map { laureateRow ->
                            Laureate(
                                name = laureateRow[LaureateTable.fullName]
                            )
                        }

                    NobelPrize(
                        id = row[PrizeTable.id],
                        year = row[PrizeTable.awardYear],
                        category = row[PrizeTable.category],
                        laureates = laureates
                    )
                }
        }

    override suspend fun findByYearAndCategory(
        year: String,
        category: String
    ): NobelPrize? =
        DatabaseFactory.dbQuery {

            PrizeTable
                .selectAll().where {
                    (PrizeTable.awardYear eq year) and
                            (PrizeTable.category eq category)
                }
                .map { row ->

                    val prizeId = row[PrizeTable.id]

                    val laureates = LaureateTable
                        .selectAll().where {
                            LaureateTable.prizeId eq prizeId
                        }
                        .map { laureateRow ->
                            Laureate(
                                name = laureateRow[LaureateTable.fullName]
                            )
                        }

                    NobelPrize(
                        id = row[PrizeTable.id],
                        year = row[PrizeTable.awardYear],
                        category = row[PrizeTable.category],
                        laureates = laureates
                    )
                }
                .singleOrNull()
        }

    override suspend fun getLaureatesByPrize(
        year: String,
        category: String
    ): List<Laureate>? =
        DatabaseFactory.dbQuery {

            PrizeTable
                .selectAll().where {
                    (PrizeTable.awardYear eq year) and
                            (PrizeTable.category eq category)
                }
                .singleOrNull()
                ?.let { prizeRow ->

                    val prizeId = prizeRow[PrizeTable.id]

                    LaureateTable
                        .selectAll().where {
                            LaureateTable.prizeId eq prizeId
                        }
                        .map { laureateRow ->
                            Laureate(
                                name = laureateRow[LaureateTable.fullName]
                            )
                        }
                }
        }

    override suspend fun saveAll(
        prizes: List<NobelPrize>
    ) =
        DatabaseFactory.dbQuery {

            prizes.forEach { prize ->

                val prizeId =
                    PrizeTable.insert {
                        it[awardYear] = prize.year
                        it[category] = prize.category
                        it[fullName] =
                            "${prize.category} ${prize.year}"
                        it[motivation] = ""
                        it[detailLink] = ""
                    } get PrizeTable.id

                prize.laureates.forEach { laureate ->

                    LaureateTable.insert {
                        it[LaureateTable.prizeId] = prizeId
                        it[fullName] = laureate.name
                        it[portion] = null
                        it[motivation] = null
                        it[portraitUrl] = null
                    }
                }
            }
        }

    override suspend fun findById(
        id: Int
    ): NobelPrize? =
        DatabaseFactory.dbQuery {

            PrizeTable
                .selectAll().where {
                    PrizeTable.id eq id
                }
                .map { row ->

                    val prizeId = row[PrizeTable.id]

                    val laureates = LaureateTable
                        .selectAll().where {
                            LaureateTable.prizeId eq prizeId
                        }
                        .map { laureateRow ->
                            Laureate(
                                name = laureateRow[LaureateTable.fullName]
                            )
                        }

                    NobelPrize(
                        id = row[PrizeTable.id],
                        year = row[PrizeTable.awardYear],
                        category = row[PrizeTable.category],
                        laureates = laureates
                    )
                }
                .singleOrNull()
        }
}