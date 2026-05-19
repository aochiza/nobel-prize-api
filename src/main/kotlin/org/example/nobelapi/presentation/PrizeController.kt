package org.example.nobelapi.presentation

import org.example.nobelapi.di.AppModule
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(val username: String, val password: String)

class PrizeController {

    fun login(route: Route) {
        route.post("/auth/login") {
            try {
                // Пробуем распарсить JSON
                val request = call.receive<LoginRequest>()
                println("Received login request: username=${request.username}, password=${request.password}")

                val token = AppModule.loginUseCase.execute(request.username, request.password)

                if (token != null) {
                    call.respond(mapOf("token" to token))
                } else {
                    call.respond(HttpStatusCode.Unauthorized, mapOf("error" to "Invalid credentials"))
                }
            } catch (e: Exception) {
                println("Error parsing request: ${e.message}")
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Invalid request body: ${e.message}"))
            }
        }
    }

    fun getAllPrizes(route: Route) {
        route.get("/prizes") {
            val prizes = AppModule.getAllPrizesUseCase.execute()
            call.respond(prizes)
        }
    }

    fun getPrizeByYearAndCategory(route: Route) {
        route.get("/prizes/{year}/{category}") {
            val year = call.parameters["year"]
            val category = call.parameters["category"]

            if (year == null || category == null) {
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Year and category are required"))
                return@get
            }

            val prize = AppModule.getPrizeByYearAndCategoryUseCase.execute(year, category)

            if (prize != null) {
                call.respond(prize)
            } else {
                call.respond(HttpStatusCode.NotFound, mapOf("error" to "Prize not found"))
            }
        }
    }

    fun getLaureatesByPrize(route: Route) {
        route.get("/prizes/{year}/{category}/laureates") {
            val year = call.parameters["year"]
            val category = call.parameters["category"]

            if (year == null || category == null) {
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Year and category are required"))
                return@get
            }

            val laureates = AppModule.getLaureatesByPrizeUseCase.execute(year, category)

            if (laureates != null) {
                call.respond(laureates)
            } else {
                call.respond(HttpStatusCode.NotFound, mapOf("error" to "Prize not found"))
            }
        }
    }
}