package org.example.nobelapi

import org.example.nobelapi.di.AppModule
import org.example.nobelapi.plugins.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0") {
        module()
    }.start(wait = true)
}

fun Application.module() {
    AppModule.init()

    //порядок ВАЖЕН
    configureContentNegotiation()  // 1. Сначала JSON
    configureCallLogging()         // 2. Логирование
    configureStatusPages()         // 3. Обработка ошибок
    configureAuthentication()      // 4. ПОТОМ аутентификация
    configureRouting()             // 5. И только потом маршруты
}