package ies.sequeros.plugins

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import ies.sequeros.application.categorias.usecases.*
import org.koin.ktor.ext.inject
import ies.sequeros.plugins.configureCategoriasRoutes
import ies.sequeros.plugins.configureProductosRoutes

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
        route("/") { 
            configureCategoriasRoutes()
            configureProductosRoutes()
        }
    }
}
