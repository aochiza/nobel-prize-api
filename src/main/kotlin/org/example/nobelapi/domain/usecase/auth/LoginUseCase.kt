package org.example.nobelapi.domain.usecase.auth

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import org.example.nobelapi.domain.repository.UserRepository
import org.example.nobelapi.plugins.JWT_ISSUER
import org.example.nobelapi.plugins.JWT_SECRET
import java.util.Date

class LoginUseCase(
    private val userRepository: UserRepository
) {

    suspend fun execute(
        username: String,
        password: String
    ): String? {

        val user =
            userRepository.findByUsername(username)
                ?: return null

        // Пока сравнение без хеширования
        if (user.passwordHash != password) {
            return null
        }

        return JWT.create()
            .withIssuer(JWT_ISSUER)
            .withAudience("nobel-client")
            .withClaim("username", user.username)
            .withClaim("role", user.role)
            .withExpiresAt(
                Date(
                    System.currentTimeMillis() +
                            30 * 60 * 1000
                )
            )
            .sign(
                Algorithm.HMAC256(JWT_SECRET)
            )
    }
}