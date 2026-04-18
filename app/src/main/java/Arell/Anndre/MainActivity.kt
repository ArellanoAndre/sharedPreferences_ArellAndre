package Arell.Anndre

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import data.CarritoManager
import data.CarritoScreen
import data.LoginScreen
import data.PreferenceManager
import data.TiendaScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = PreferenceManager(this)
        val carritoManager = CarritoManager(this)

        setContent {

            var screen by remember {
                mutableStateOf(if (prefs.isLoggedIn()) "TIENDA" else "LOGIN")
            }

            var carrito by remember {
                mutableStateOf(carritoManager.obtenerCarrito())
            }

            when (screen) {

                "LOGIN" -> LoginScreen {
                    prefs.saveLoginStatus(true)
                    screen = "TIENDA"
                }

                "TIENDA" -> TiendaScreen(
                    carrito,
                    onAdd = {
                        carrito.add(it)
                        carritoManager.guardarCarrito(carrito)
                    },
                    onCarrito = { screen = "CARRITO" }
                )

                "CARRITO" -> CarritoScreen(
                    carrito,
                    onBack = { screen = "TIENDA" }
                )
            }
        }
    }
}