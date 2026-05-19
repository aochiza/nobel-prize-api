package org.example.nobelapi.domain.usecase

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import org.example.nobelapi.plugins.JWT_ISSUER
import org.example.nobelapi.plugins.JWT_SECRET
import java.util.*

class LoginUseCase {
    fun execute(username: String, password: String): String? {
        return if (username == "admin" && password == "secret") {
            JWT.create()
                .withIssuer(JWT_ISSUER)
                .withAudience("nobel-client")
                .withExpiresAt(Date(System.currentTimeMillis() + 30 * 60 * 1000))
                .sign(Algorithm.HMAC256(JWT_SECRET))
        } else null
    }
}