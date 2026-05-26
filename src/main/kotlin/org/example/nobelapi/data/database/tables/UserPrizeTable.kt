package org.example.nobelapi.data.database.tables

import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.javatime.CurrentTimestamp
import org.jetbrains.exposed.sql.javatime.timestamp

object UserPrizeTable : Table("user_prizes") {
    val userId = integer("user_id").references(UserTable.id)
    val prizeId = integer("prize_id").references(PrizeTable.id)
    val addedAt = timestamp("added_at").defaultExpression(CurrentTimestamp)

    override val primaryKey = PrimaryKey(userId, prizeId)
}