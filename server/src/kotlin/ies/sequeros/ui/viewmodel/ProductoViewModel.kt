package ies.sequeros.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import ies.sequeros.domain.models.Producto
import ies.sequeros.domain.models.Categoria
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ProductoViewModel(
    private val getProductos: () -> List<Producto> = { emptyList() },
    private val getCategoria: (String) -> Categoria? = { null }
) : ViewModel() {

    var productos by mutableStateOf<List<Producto>>(emptyList())
    var categoria by mutableStateOf<Categoria?>(null)
    var isLoading by mutableStateOf(false)
    var error by mutableStateOf<String?>(null)

    fun loadProductos() = viewModelScope.launch(Dispatchers.IO) {
        try {
            isLoading = true
            error = null
            productos = getProductos()
        } catch (e: Exception) {
            error = e.message ?: "Error al cargar productos"
        } finally {
            isLoading = false
        }
    }

    fun loadCategoria(id: String) = viewModelScope.launch(Dispatchers.IO) {
        try {
            isLoading = true
            error = null
            categoria = getCategoria(id)
        } catch (e: Exception) {
            error = e.message ?: "Error al cargar categoría"
        } finally {
            isLoading = false
        }
    }
}
