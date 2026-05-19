package org.example.nobelapi.data.datasource

import org.example.nobelapi.domain.model.*

object NobelPrizeDataSource {
    fun loadPrizes(): List<NobelPrize> = listOf(
        NobelPrize(
            year = "2023",
            category = "physics",
            laureates = listOf(
                Laureate("Pierre Agostini"),
                Laureate("Ferenc Krausz"),
                Laureate("Anne L'Huillier")
            )
        ),
        NobelPrize(
            year = "2023",
            category = "chemistry",
            laureates = listOf(
                Laureate("Moungi Bawendi"),
                Laureate("Louis Brus"),
                Laureate("Alexei Ekimov")
            )
        ),
        NobelPrize(
            year = "2023",
            category = "medicine",
            laureates = listOf(
                Laureate("Katalin Karikó"),
                Laureate("Drew Weissman")
            )
        ),
        NobelPrize(
            year = "2022",
            category = "physics",
            laureates = listOf(
                Laureate("Alain Aspect"),
                Laureate("John Clauser"),
                Laureate("Anton Zeilinger")
            )
        ),
        NobelPrize(
            year = "2022",
            category = "chemistry",
            laureates = listOf(
                Laureate("Carolyn Bertozzi"),
                Laureate("Morten Meldal"),
                Laureate("Karl Barry Sharpless")
            )
        ),
        NobelPrize(
            year = "2020",
            category = "chemistry",
            laureates = listOf(
                Laureate("Emmanuelle Charpentier"),
                Laureate("Jennifer Doudna")
            )
        ),
        NobelPrize(
            year = "2020",
            category = "physics",
            laureates = listOf(
                Laureate("Roger Penrose"),
                Laureate("Reinhard Genzel"),
                Laureate("Andrea Ghez")
            )
        )
    )
}