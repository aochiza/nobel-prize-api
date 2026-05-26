package org.example.nobelapi.data.database.tables

import org.jetbrains.exposed.sql.Table

object PrizeTable : Table("prizes") {
    val id = integer("id").autoIncrement()
    val awardYear = varchar("award_year", 10)
    val category = varchar("category", 100)
    val fullName = varchar("full_name", 500)
    val motivation = text("motivation")
    val detailLink = varchar("detail_link", 500)

    override val primaryKey = PrimaryKey(id)
}