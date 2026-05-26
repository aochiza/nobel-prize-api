package org.example.nobelapi.plugins

import org.example.nobelapi.presentation.controllers.AuthController
import org.example.nobelapi.presentation.controllers.PrizeController
import org.example.nobelapi.presentation.controllers.UserController
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.routing.*

fun Application.configureRouting() {

    val authController = AuthController()
    val prizeController = PrizeController()
    val userController = UserController()

    routing {

        // Публичные маршруты
        authController.login(this)

        prizeController.getAllPrizes(this)
        prizeController.getPrizeByYearAndCategory(this)
        prizeController.getLaureatesByPrize(this)

        // Защищённые маршруты
        authenticate("jwt") {

            userController.getProfile(this)
            userController.getFavorites(this)
            userController.addFavorite(this)
            userController.removeFavorite(this)
        }
    }
}