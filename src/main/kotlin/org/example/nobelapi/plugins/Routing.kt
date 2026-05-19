package org.example.nobelapi.plugins

import org.example.nobelapi.presentation.PrizeController
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    val prizeController = PrizeController()

    routing {
        // Публичный маршрут (без аутентификации)
        prizeController.login(this)

        // Защищённые маршруты
        authenticate("jwt") {
            prizeController.getAllPrizes(this)
            prizeController.getPrizeByYearAndCategory(this)
            prizeController.getLaureatesByPrize(this)
        }
    }
}