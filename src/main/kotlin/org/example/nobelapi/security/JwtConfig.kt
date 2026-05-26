package org.example.nobelapi.security

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import java.util.Date

object JwtConfig {
    private const val SECRET = "my-very-secure-secret-key-32-chars-plus"
    private const val ISSUER = "nobel-api"
    private const val AUDIENCE = "nobel-client"
    private const val TOKEN_EXPIRATION_MS = 30 * 60 * 1000L // 30 минут

    fun generateToken(username: String, role: String = "user"): String {
        return JWT.create()
            .withIssuer(ISSUER)
            .withAudience(AUDIENCE)
            .withClaim("username", username)
            .withClaim("role", role)
            .withExpiresAt(Date(System.currentTimeMillis() + TOKEN_EXPIRATION_MS))
            .sign(Algorithm.HMAC256(SECRET))
    }

    fun getVerifier() = JWT.require(Algorithm.HMAC256(SECRET))
        .withIssuer(ISSUER)
        .build()
}