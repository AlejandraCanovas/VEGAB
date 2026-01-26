package ies.sequeros.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ies.sequeros.ui.viewmodel.ProductoViewModel
import ies.sequeros.domain.models.Producto

@Composable
fun ProductoScreen(
    viewModel: ProductoViewModel,
    onNavigateToDetail: (String) -> Unit = {}
) {
    LaunchedEffect(Unit) {
        viewModel.loadProductos()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Productos",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            if (viewModel.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(androidx.compose.ui.Alignment.CenterHorizontally))
            } else if (viewModel.error != null) {
                Text(
                    text = "Error: ${viewModel.error}",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(16.dp)
                )
            } else if (viewModel.productos.isEmpty()) {
                Text(
                    text = "No hay productos disponibles",
                    modifier = Modifier.padding(16.dp)
                )
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(viewModel.productos) { producto ->
                        ProductoItem(
                            producto = producto,
                            onNavigate = { onNavigateToDetail(producto.id.toString()) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ProductoItem(
    producto: Producto,
    onNavigate: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Nombre: ${producto.nombre}",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Descripción: ${producto.descripcion}",
                    style = MaterialTheme.typography.bodySmall
                )
                Text(
                    text = "Precio: ${producto.precio}",
                    style = MaterialTheme.typography.bodySmall
                )
                Text(
                    text = "Activo: ${producto.activo}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Button(onClick = onNavigate) {
                Text("Ver")
            }
        }
    }
}
