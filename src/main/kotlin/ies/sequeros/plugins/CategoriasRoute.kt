package ies.sequeros.plugins

import ies.sequeros.application.categorias.AddCategoriaCommand
import ies.sequeros.application.categorias.UpdateCategoriaCommand
import ies.sequeros.application.categorias.usecases.*
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.plugins.BadRequestException
import io.ktor.server.plugins.NotFoundException
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import java.util.UUID
import org.koin.ktor.ext.inject

fun Route.configureCategoriasRoutes() {
    route("/categorias") {
        get {
            val useCase by inject<GetAllCategoriaUseCase>()
            val items = useCase()
            call.respond(items)
        }

        post {
            val useCase by inject<AddCategoriaUseCase>()
            val command = call.receive<AddCategoriaCommand>()
            val item = useCase(command)
            // location para que el cliente pueda acceder al recurso desde la url
            val location = "${call.request.uri}/${item.id}"
            call.response.header(HttpHeaders.Location, location)
            call.respond(HttpStatusCode.Created, item)
        }

        get("/{id}") {
            val useCase by inject<GetCategoriaUseCase>()
            // se valida que exista
            val stringId =
                    call.parameters["id"]
                            ?: throw BadRequestException("El parámetro id es obligatorio")
            val id = UUID.fromString(stringId)
            val categoria =
                    useCase(id) ?: throw NotFoundException("Categoría con id $id no encontrada")
            call.respond(HttpStatusCode.OK, categoria)
        }

        delete("/{id}") {
            val useCase by inject<DeleteCategoriaUseCase>()
            // se valida que exista
            val stringId =
                    call.parameters["id"]
                            ?: throw BadRequestException("El parámetro id es obligatorio")
            val id = UUID.fromString(stringId)
            val categoria = useCase(id)
            call.respond(HttpStatusCode.OK, categoria)
        }

        put("/{id}") {
            val useCase by inject<UpdateCategoriaUseCase>()
            // se valida que exista
            val stringId =
                    call.parameters["id"]
                            ?: throw BadRequestException("El parámetro id es obligatorio")
            val id = UUID.fromString(stringId)
            val command = call.receive<UpdateCategoriaCommand>()

            // Crear el comando con el id de la URL
            val updateCommand =
                    UpdateCategoriaCommand(
                            id = id,
                            nombre = command.nombre,
                            descripcion = command.descripcion,
                            activo = command.activo
                    )

            val categoria =
                    useCase(updateCommand)
                            ?: throw NotFoundException("Categoría con id $id no encontrada")

            call.respond(HttpStatusCode.OK, categoria)
        }
    }
}
