package org.example.nobelapi.presentation.controllers

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.nobelapi.di.AppModule
import kotlinx.serialization.Serializable

class UserController {

    @Serializable
    data class UserProfileResponse(
        val id: Int,
        val username: String,
        val role: String
    )

    fun getProfile(route: Route) {

        route.get("/users/me") {

            val principal =
                call.principal<JWTPrincipal>()

            val username =
                principal?.payload
                    ?.getClaim("username")
                    ?.asString()

            if (username == null) {
                call.respond(
                    HttpStatusCode.Unauthorized,
                    mapOf("error" to "Invalid token")
                )
                return@get
            }

            val user =
                AppModule.userRepository
                    .findByUsername(username)

            if (user == null) {
                call.respond(
                    HttpStatusCode.NotFound,
                    mapOf("error" to "User not found")
                )
                return@get
            }

            call.respond(
                UserProfileResponse(
                    id = user.id,
                    username = user.username,
                    role = user.role
                )
            )
        }
    }

    fun getFavorites(route: Route) {

        route.get("/users/me/prizes") {

            val principal =
                call.principal<JWTPrincipal>()

            val username =
                principal?.payload
                    ?.getClaim("username")
                    ?.asString()

            if (username == null) {
                call.respond(
                    HttpStatusCode.Unauthorized,
                    mapOf("error" to "Invalid token")
                )
                return@get
            }

            val user =
                AppModule.userRepository
                    .findByUsername(username)

            if (user == null) {
                call.respond(
                    HttpStatusCode.NotFound,
                    mapOf("error" to "User not found")
                )
                return@get
            }

            val favorites =
                AppModule
                    .getUserFavoritePrizesUseCase
                    .execute(user.id)

            call.respond(favorites)
        }
    }

    fun addFavorite(route: Route) {

        route.post("/users/me/prizes/{prizeId}") {

            val prizeId =
                call.parameters["prizeId"]
                    ?.toIntOrNull()

            val principal =
                call.principal<JWTPrincipal>()

            val username =
                principal?.payload
                    ?.getClaim("username")
                    ?.asString()

            if (username == null || prizeId == null) {
                call.respond(
                    HttpStatusCode.BadRequest,
                    mapOf("error" to "Invalid request")
                )
                return@post
            }

            val user =
                AppModule.userRepository
                    .findByUsername(username)

            if (user == null) {
                call.respond(
                    HttpStatusCode.NotFound,
                    mapOf("error" to "User not found")
                )
                return@post
            }

            val success =
                AppModule
                    .addFavoritePrizeUseCase
                    .execute(
                        user.id,
                        prizeId
                    )

            if (success) {
                call.respond(
                    HttpStatusCode.Created,
                    mapOf(
                        "message" to
                                "Prize added to favorites"
                    )
                )
            } else {
                call.respond(
                    HttpStatusCode.NotFound,
                    mapOf(
                        "error" to
                                "Prize not found"
                    )
                )
            }
        }
    }

    fun removeFavorite(route: Route) {

        route.delete("/users/me/prizes/{prizeId}") {

            val prizeId =
                call.parameters["prizeId"]
                    ?.toIntOrNull()

            val principal =
                call.principal<JWTPrincipal>()

            val username =
                principal?.payload
                    ?.getClaim("username")
                    ?.asString()

            if (username == null || prizeId == null) {
                call.respond(
                    HttpStatusCode.BadRequest,
                    mapOf("error" to "Invalid request")
                )
                return@delete
            }

            val user =
                AppModule.userRepository
                    .findByUsername(username)

            if (user == null) {
                call.respond(
                    HttpStatusCode.NotFound,
                    mapOf("error" to "User not found")
                )
                return@delete
            }

            AppModule
                .removeFavoritePrizeUseCase
                .execute(
                    user.id,
                    prizeId
                )

            call.respond(
                mapOf(
                    "message" to
                            "Prize removed from favorites"
                )
            )
        }
    }
}