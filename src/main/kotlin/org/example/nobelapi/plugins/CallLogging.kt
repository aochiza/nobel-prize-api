package org.example.nobelapi.plugins

import io.ktor.server.application.*
import io.ktor.server.plugins.calllogging.*
import io.ktor.server.request.httpMethod
import io.ktor.server.request.path
import org.slf4j.event.Level

fun Application.configureCallLogging() {
    install(CallLogging) {
        level = Level.INFO
        format { call ->
            val status = call.response.status()
            "${call.request.httpMethod.value} ${call.request.path()} -> $status"
        }
        filter { call -> call.request.path().startsWith("/prizes") || call.request.path().startsWith("/auth") }
    }
}