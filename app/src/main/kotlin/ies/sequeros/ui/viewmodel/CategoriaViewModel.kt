package ies.sequeros.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import ies.sequeros.domain.models.Categoria
import ies.sequeros.domain.models.Producto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CategoriaViewModel(
    private val getCategorias: () -> List<Categoria> = { emptyList() },
    private val getProductos: (String) -> List<Producto> = { emptyList() }
) : ViewModel() {

    var categorias by mutableStateOf<List<Categoria>>(emptyList())
    var productos by mutableStateOf<List<Producto>>(emptyList())
    var isLoading by mutableStateOf(false)
    var error by mutableStateOf<String?>(null)

    fun loadCategorias() = viewModelScope.launch(Dispatchers.IO) {
        try {
            isLoading = true
            error = null
            categorias = getCategorias()
        } catch (e: Exception) {
            error = e.message ?: "Error al cargar categorías"
        } finally {
            isLoading = false
        }
    }

    fun loadProductos(id: String) = viewModelScope.launch(Dispatchers.IO) {
        try {
            isLoading = true
            error = null
            productos = getProductos(id)
        } catch (e: Exception) {
            error = e.message ?: "Error al cargar productos"
        } finally {
            isLoading = false
        }
    }
}
