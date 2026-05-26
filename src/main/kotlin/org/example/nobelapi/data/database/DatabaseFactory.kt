package org.example.nobelapi.data.database

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.example.nobelapi.data.database.tables.*
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import org.jetbrains.exposed.sql.transactions.transaction

object DatabaseFactory {

    private lateinit var dataSource: HikariDataSource

    private const val DB_HOST = "localhost"
    private const val DB_PORT = 5432
    private const val DB_NAME = "nobel_prize_db"  // ← база, которую создали
    private const val DB_USER = "postgres"
    private const val DB_PASSWORD = "postgres"

    fun init() {
        val jdbcUrl = "jdbc:postgresql://$DB_HOST:$DB_PORT/$DB_NAME"

        val config = HikariConfig().apply {
            this.jdbcUrl = jdbcUrl
            driverClassName = "org.postgresql.Driver"
            username = DB_USER
            password = DB_PASSWORD
            maximumPoolSize = 10
            minimumIdle = 2
            idleTimeout = 300000
            maxLifetime = 1800000
            connectionTimeout = 30000
            isAutoCommit = false
        }

        dataSource = HikariDataSource(config)
        Database.connect(dataSource)

        // Создаём таблицы при первом запуске
        transaction {
            SchemaUtils.createMissingTablesAndColumns(
                UserTable,
                PrizeTable,
                LaureateTable,
                UserPrizeTable
            )
        }

        println("✅ Подключено к PostgreSQL! База: $DB_NAME")
    }

    suspend fun <T> dbQuery(block: suspend () -> T): T =
        newSuspendedTransaction { block() }
}