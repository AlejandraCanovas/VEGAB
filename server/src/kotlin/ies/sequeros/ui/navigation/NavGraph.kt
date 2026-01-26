package ies.sequeros.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import ies.sequeros.ui.screens.CategoriaScreen
import ies.sequeros.ui.screens.ProductoScreen
import ies.sequeros.ui.viewmodel.CategoriaViewModel
import ies.sequeros.ui.viewmodel.ProductoViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    categoriaViewModel: CategoriaViewModel,
    productoViewModel: ProductoViewModel
) {
    NavHost(
        navController = navController,
        startDestination = AppRoutes.Categorias.route
    ) {
        composable(AppRoutes.Categorias.route) {
            CategoriaScreen(
                viewModel = categoriaViewModel,
                onNavigateToDetail = { id ->
                    navController.navigate(AppRoutes.CategoriaDetail.createRoute(id))
                }
            )
        }

        composable(AppRoutes.Productos.route) {
            ProductoScreen(
                viewModel = productoViewModel,
                onNavigateToDetail = { id ->
                    navController.navigate(AppRoutes.ProductoDetail.createRoute(id))
                }
            )
        }

        composable(AppRoutes.CategoriaDetail.route) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id") ?: return@composable
            CategoriaScreen(
                viewModel = categoriaViewModel,
                onNavigateToDetail = { newId ->
                    if (newId != id) {
                        navController.navigate(AppRoutes.CategoriaDetail.createRoute(newId))
                    }
                }
            )
        }

        composable(AppRoutes.ProductoDetail.route) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id") ?: return@composable
            ProductoScreen(
                viewModel = productoViewModel,
                onNavigateToDetail = { newId ->
                    if (newId != id) {
                        navController.navigate(AppRoutes.ProductoDetail.createRoute(newId))
                    }
                }
            )
        }
    }
}
