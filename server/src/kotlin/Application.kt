package ies.sequeros

import ies.sequeros.plugins.*
import io.ktor.server.application.*
import io.ktor.server.netty.EngineMain

fun main(args: Array<String>): Unit = EngineMain.main(args)

fun Application.module() {
    configureFrameworks()      // Koin primero
    configureSerialization()   // JSON
    configureRouting()         // Rutas
}