package ies.sequeros.ui.navigation

sealed class AppRoutes(val route: String) {
    object Categorias : AppRoutes("categorias")
    object Productos : AppRoutes("productos")
    object CategoriaDetail : AppRoutes("categoria/{id}") {
        fun createRoute(id: String) = "categoria/$id"
    }
    object ProductoDetail : AppRoutes("producto/{id}") {
        fun createRoute(id: String) = "producto/$id"
    }
}
