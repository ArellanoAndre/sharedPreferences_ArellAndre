package data

object ListaProducto {


        val productos = listOf(
            Producto(1, "Camisa Negra", 299.99, "", "Camisa elegante negra"),
            Producto(2, "Tenis Nike", 1200.00, "", "Tenis deportivos"),
            Producto(3, "Sudadera", 499.99, "", "Sudadera cómoda"),
            Producto(4, "Jeans", 799.99, "", "Pantalón de mezclilla"),
            Producto(5, "Gorra", 199.99, "", "Gorra casual")
        )

        fun filtrarProductos(texto: String): List<Producto> {
            return if (texto.isEmpty()) {
                productos
            } else {
                productos.filter {
                    it.nombre.contains(texto, ignoreCase = true)
                }
            }
        }

        fun obtenerPorId(id: Int): Producto? {
            return productos.find { it.id == id }
        }
    }