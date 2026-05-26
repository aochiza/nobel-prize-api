package org.example.nobelapi.domain.usecase.user

import org.example.nobelapi.domain.model.User
import org.example.nobelapi.domain.repository.UserRepository

class GetUserProfileUseCase(
    private val userRepository: UserRepository
) {

    suspend fun execute(username: String): User? {
        return userRepository.findByUsername(username)
    }
}