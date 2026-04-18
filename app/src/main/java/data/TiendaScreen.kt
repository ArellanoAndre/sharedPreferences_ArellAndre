package data

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
fun TiendaScreen(
    carrito: List<Int>,
    onAdd: (Int) -> Unit,
    onCarrito: () -> Unit
) {

    var texto by remember { mutableStateOf("") }
    var lista by remember { mutableStateOf(ListaProducto.productos) }

    Column {

        OutlinedTextField(
            value = texto,
            onValueChange = {
                texto = it
                lista = ProductosProvider.filtrarProductos(it)
            },
            label = { Text("Buscar") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(onClick = { onCarrito() }) {
            Text("Ir al carrito (${carrito.size})")
        }

        LazyColumn {
            items(lista) { producto ->

                Column(modifier = Modifier.padding(10.dp)) {

                    Text(producto.nombre)
                    Text("$${producto.precio}")

                    Button(onClick = { onAdd(producto.id) }) {
                        Text("Agregar")
                    }
                }
            }
        }
    }
}