package org.example.nobelapi.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class NobelPrize(
    val id: Int,
    val year: String,
    val category: String,
    val laureates: List<Laureate>

)