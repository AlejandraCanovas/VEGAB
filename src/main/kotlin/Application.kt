package ies.sequeros

import ies.sequeros.plugins.*
import io.ktor.server.application.*

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    configureFrameworks()      // Koin primero
    configureSerialization()   // JSON
    configureRouting()         // Rutas
}