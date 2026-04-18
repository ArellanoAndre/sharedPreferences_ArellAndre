package data


    import android.content.Context

    class CarritoManager(context: Context) {

        private val prefs = context.getSharedPreferences("carrito", Context.MODE_PRIVATE)

        fun guardarCarrito(ids: List<Int>) {
            val texto = ids.joinToString(",")
            prefs.edit().putString("productos", texto).apply()
        }

        fun obtenerCarrito(): MutableList<Int> {
            val texto = prefs.getString("productos", "") ?: ""
            if (texto.isEmpty()) return mutableListOf()

            return texto.split(",").map { it.toInt() }.toMutableList()
        }

        fun limpiar() {
            prefs.edit().clear().apply()
        }
    }