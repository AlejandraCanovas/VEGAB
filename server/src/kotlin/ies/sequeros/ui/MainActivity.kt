package ies.sequeros.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.remember
import androidx.navigation.compose.rememberNavController
import ies.sequeros.ui.navigation.NavGraph
import ies.sequeros.ui.viewmodel.CategoriaViewModel
import ies.sequeros.ui.viewmodel.ProductoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface {
                    val navController = rememberNavController()
                    
                    // Crear ViewModels
                    val categoriaViewModel = remember { CategoriaViewModel() }
                    val productoViewModel = remember { ProductoViewModel() }
                    
                    // Configurar navegación
                    NavGraph(
                        navController = navController,
                        categoriaViewModel = categoriaViewModel,
                        productoViewModel = productoViewModel
                    )
                }
            }
        }
    }
}
