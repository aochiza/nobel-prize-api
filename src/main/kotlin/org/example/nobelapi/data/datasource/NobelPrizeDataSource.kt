package org.example.nobelapi.data.datasource

import org.example.nobelapi.domain.model.*

object NobelPrizeDataSource {
    fun loadPrizes(): List<NobelPrize> = listOf(
        NobelPrize(
            id = 1,
            year = "2023",
            category = "physics",
            laureates = listOf(
                Laureate("Pierre Agostini"),
                Laureate("Ferenc Krausz"),
                Laureate("Anne L'Huillier")
            )
        ),
        NobelPrize(
            id = 2,
            year = "2023",
            category = "chemistry",
            laureates = listOf(
                Laureate("Moungi Bawendi"),
                Laureate("Louis Brus"),
                Laureate("Alexei Ekimov")
            )
        ),
        NobelPrize(
            id = 3,
            year = "2023",
            category = "medicine",
            laureates = listOf(
                Laureate("Katalin Karikó"),
                Laureate("Drew Weissman")
            )
        ),
        NobelPrize(
            id = 4,
            year = "2022",
            category = "physics",
            laureates = listOf(
                Laureate("Alain Aspect"),
                Laureate("John Clauser"),
                Laureate("Anton Zeilinger")
            )
        ),
        NobelPrize(
            id = 5,
            year = "2022",
            category = "chemistry",
            laureates = listOf(
                Laureate("Carolyn Bertozzi"),
                Laureate("Morten Meldal"),
                Laureate("Karl Barry Sharpless")
            )
        ),
        NobelPrize(
            id = 6,
            year = "2020",
            category = "chemistry",
            laureates = listOf(
                Laureate("Emmanuelle Charpentier"),
                Laureate("Jennifer Doudna")
            )
        ),
        NobelPrize(
            id = 7,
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