package org.example.nobelapi.domain.repository

import org.example.nobelapi.domain.model.User

interface UserRepository {

    suspend fun findByUsername(username: String): User?

    suspend fun createUser(
        username: String,
        passwordHash: String
    ): User

    suspend fun findById(id: Int): User?
}