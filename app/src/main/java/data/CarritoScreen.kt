package data

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CarritoScreen(
    carrito: List<Int>,
    onBack: () -> Unit
) {


    val productos = carrito.mapNotNull {
        ListaProducto.obtenerPorId(it)

    }

    val total = productos.sumOf { it.precio }

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Carrito", style = MaterialTheme.typography.headlineMedium)

        LazyColumn {
            items(productos) {
                Text("${it.nombre} - $${it.precio}")
            }
        }

        Text("Total: $${total}")

        Button(onClick = { onBack() }) {
            Text("Volver")
        }
    }
}