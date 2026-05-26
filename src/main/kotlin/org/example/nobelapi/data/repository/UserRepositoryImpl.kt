package org.example.nobelapi.data.repository

import org.example.nobelapi.data.database.DatabaseFactory
import org.example.nobelapi.data.database.tables.LaureateTable
import org.example.nobelapi.data.database.tables.PrizeTable
import org.example.nobelapi.data.database.tables.UserTable
import org.example.nobelapi.domain.model.NobelPrize
import org.example.nobelapi.domain.model.User
import org.example.nobelapi.domain.repository.UserRepository
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.select
import org.jetbrains.exposed.sql.insertAndGetId
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.selectAll


class UserRepositoryImpl : UserRepository {

    override suspend fun findByUsername(username: String): User? = DatabaseFactory.dbQuery {
        UserTable
            .selectAll().where { UserTable.username eq username }
            .map { row ->
                User(
                    id = row[UserTable.id],
                    username = row[UserTable.username],
                    passwordHash = row[UserTable.passwordHash],
                    role = row[UserTable.role]
                )
            }
            .singleOrNull()
    }

    override suspend fun createUser(username: String, passwordHash: String): User = DatabaseFactory.dbQuery {
        val inserted = UserTable.insert {
            it[UserTable.username] = username
            it[UserTable.passwordHash] = passwordHash
            it[UserTable.role] = "user"
        }

        User(
            id = inserted[UserTable.id],
            username = username,
            passwordHash = passwordHash,
            role = "user"
        )
    }

    override suspend fun findById(id: Int): User? = DatabaseFactory.dbQuery {
        UserTable
            .selectAll().where { UserTable.id eq id }
            .map { row ->
                User(
                    id = row[UserTable.id],
                    username = row[UserTable.username],
                    passwordHash = row[UserTable.passwordHash],
                    role = row[UserTable.role]
                )
            }
            .singleOrNull()
    }

    suspend fun saveAll(prizes: List<NobelPrize>) =
        DatabaseFactory.dbQuery {

            prizes.forEach { prize ->

                val insertedPrize = PrizeTable.insert {
                    it[awardYear] = prize.year
                    it[category] = prize.category
                    it[fullName] = "${prize.category} ${prize.year}"
                    it[motivation] = ""
                    it[detailLink] = ""
                }

                val prizeId = insertedPrize[PrizeTable.id]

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
}