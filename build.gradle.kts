plugins {
    kotlin("jvm") version "2.0.21"
    kotlin("plugin.serialization") version "2.0.21"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // Ktor core
    implementation("io.ktor:ktor-server-core-jvm:3.0.0")
    implementation("io.ktor:ktor-server-netty-jvm:3.0.0")

    // JSON
    implementation("io.ktor:ktor-server-content-negotiation-jvm:3.0.0")
    implementation("io.ktor:ktor-serialization-kotlinx-json-jvm:3.0.0")

    // Auth
    implementation("io.ktor:ktor-server-auth-jvm:3.0.0")
    implementation("io.ktor:ktor-server-auth-jwt-jvm:3.0.0")

    // Status Pages
    implementation("io.ktor:ktor-server-status-pages-jvm:3.0.0")

    // Logging
    implementation("io.ktor:ktor-server-call-logging-jvm:3.0.0")
    implementation("ch.qos.logback:logback-classic:1.4.14")

    // JWT
    implementation("com.auth0:java-jwt:4.4.0")

    // Serialization
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.0")
}

kotlin {
    jvmToolchain(17)
}

// 👇 ЭТОТ БЛОК ДОЛЖЕН БЫТЬ В КОНЦЕ ФАЙЛА
tasks.register<JavaExec>("runServer") {
    mainClass.set("org.example.nobelapi.ApplicationKt")
    classpath = sourceSets.main.get().runtimeClasspath
    description = "Запускает Ktor сервер"
    group = "application"
}