package ies.sequeros.plugins

import ies.sequeros.application.productos.AddProductoCommand
import ies.sequeros.application.productos.UpdateProductoCommand
import ies.sequeros.application.productos.usecases.*
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.plugins.BadRequestException
import io.ktor.server.plugins.NotFoundException
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import java.util.UUID
import org.koin.ktor.ext.inject

fun Route.configureProductosRoutes() {
    route("/productos") {
        get {
             val useCase by inject<GetAllProductoUseCase>()
            val items = useCase()
            call.respond(items)
            call.respondText("Lista de productos")
        }
        post {
            val useCase by inject<AddProductoUseCase>()
            val command = call.receive<AddProductoCommand>()
            var item = useCase(command)
            // location para que el cliente pueda acceder al recurso
            val location = "${call.request.uri}/${item.id}"
            call.response.header(HttpHeaders.Location, location)
            call.respond(HttpStatusCode.Created, item)
        }
        get("/{id}") {
            val useCase by inject<GetProductoUseCase>()
            // se valida que exista, seria necesario tambien el formato correcto
            val stringId =
                    call.parameters["id"]
                            ?: throw BadRequestException("El parámetro id es obligatorio")

            val id = UUID.fromString(stringId)
            val prod = useCase(id) ?: throw BadRequestException("El parámetro id es obligatorio")
            call.respond(HttpStatusCode.OK, prod)
        }
        delete("/{id}") {
            val useCase by inject<DeleteProductoUseCase>()
            // se valida que exista, seria necesario tambien el formato correcto
            val stringId =
                    call.parameters["id"]
                            ?: throw BadRequestException("El parámetro id es obligatorio")
            val id = UUID.fromString(stringId)
            val prod = useCase(id)
            call.respond(HttpStatusCode.OK, prod)
        }

        put("/{id}") {
            val useCase by inject<UpdateProductoUseCase>()
            // se valida que exista
            val stringId =
                    call.parameters["id"]
                            ?: throw BadRequestException("El parámetro id es obligatorio")
            val id = UUID.fromString(stringId)
            val command = call.receive<UpdateProductoCommand>()

            // Crear el comando con el id de la URL
            val updateCommand =
                    UpdateProductoCommand(
                            id = id,
                            nombre = command.nombre,
                            descripcion = command.descripcion,
                            categoriaId = command.categoriaId,
                            precio = command.precio,
                            activo = command.activo
                    )

            val producto =
                    useCase(updateCommand)
                            ?: throw NotFoundException("Producto con id $id no encontrado")

            call.respond(HttpStatusCode.OK, producto)
        }
    }
}
