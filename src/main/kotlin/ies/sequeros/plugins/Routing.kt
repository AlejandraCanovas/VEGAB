package ies.sequeros.plugins

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {

    install(StatusPages) {
        exception<Throwable> { call, cause ->
            this@configureRouting.log.error("Error en la aplicación", cause)
            call.respondText(
                text = "500: ${cause.message}\n\nStacktrace:\n${cause.stackTraceToString()}",
                status = HttpStatusCode.InternalServerError
            )
        }
    }
 
    routing {
        route(""){
            get("/") {
                call.respondText("¡La API está funcionando correctamente!", ContentType.Text.Plain)
            }
        }
        route("/api") {  // o la ruta base que uses
            configureCategoriasRoutes()
            configureProductosRoutes()
        }
    }
}
