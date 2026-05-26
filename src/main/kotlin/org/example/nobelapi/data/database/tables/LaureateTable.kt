package org.example.nobelapi.data.database.tables

import org.jetbrains.exposed.sql.Table

object LaureateTable : Table("laureates") {
    val id = integer("id").autoIncrement()
    val prizeId = integer("prize_id").references(PrizeTable.id)
    val fullName = varchar("full_name", 500)
    val portion = varchar("portion", 50).nullable()
    val motivation = text("motivation").nullable()
    val portraitUrl = varchar("portrait_url", 500).nullable()

    override val primaryKey = PrimaryKey(id)
}