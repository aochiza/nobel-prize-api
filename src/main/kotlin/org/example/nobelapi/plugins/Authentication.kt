package org.example.nobelapi.plugins

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*

const val JWT_SECRET = "my-very-secure-secret-key-32-chars-plus"
const val JWT_ISSUER = "nobel-api"
const val JWT_REALM = "Nobel API"

fun Application.configureAuthentication() {
    install(Authentication) {
        jwt("jwt") {
            realm = JWT_REALM
            verifier(
                JWT.require(Algorithm.HMAC256(JWT_SECRET))
                    .withIssuer(JWT_ISSUER)
                    .build()
            )
            validate { credential ->
                if (credential.payload.audience.contains("nobel-client")) {
                    JWTPrincipal(credential.payload)
                } else {
                    null
                }
            }
        }
    }
}