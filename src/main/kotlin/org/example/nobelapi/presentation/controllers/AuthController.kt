package org.example.nobelapi.presentation.controllers

import org.example.nobelapi.di.AppModule
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(val username: String, val password: String)

@Serializable
data class LoginResponse(val token: String)

class AuthController {

    fun login(route: Route) {
        route.post("/auth/login") {
            try {
                val request = call.receive<LoginRequest>()
                val result = AppModule.loginUseCase.execute(request.username, request.password)

                if (result != null) {
                    call.respond(LoginResponse(result))
                } else {
                    call.respond(HttpStatusCode.Unauthorized, mapOf("error" to "Invalid credentials"))
                }
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Invalid request body"))
            }
        }
    }
}