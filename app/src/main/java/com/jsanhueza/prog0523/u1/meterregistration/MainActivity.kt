package com.jsanhueza.prog0523.u1.meterregistration

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jsanhueza.prog0523.u1.meterregistration.data.MedidorDatabase
import com.jsanhueza.prog0523.u1.meterregistration.ui.*
import com.jsanhueza.prog0523.u1.meterregistration.ui.theme.MeterRegistrationTheme
import java.util.*

class MainActivity : ComponentActivity() {

    private val db by lazy { MedidorDatabase.obtenerBaseDatos(this) }
    private val viewModel: MedidorViewModel by viewModels {
        MedidorViewModelFactory(db.medidorDao())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MeterRegistrationTheme {
                NavegacionApp(viewModel, alCambiarIdioma = { cambiarIdioma() })
            }
        }
    }

    private fun cambiarIdioma() {
        val localeActual = resources.configuration.locales[0]
        val nuevoIdioma = if (localeActual.language == "en") "es" else "en"
        val locale = Locale(nuevoIdioma)
        Locale.setDefault(locale)
        val config = Configuration(resources.configuration)
        config.setLocale(locale)
        resources.updateConfiguration(config, resources.displayMetrics)
        recreate()
    }
}

@Composable
fun NavegacionApp(viewModel: MedidorViewModel, alCambiarIdioma: () -> Unit) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "lista") {
        composable("lista") {
            PantallaLista(
                viewModel = viewModel,
                alAgregarClick = { navController.navigate("formulario") },
                alCambiarIdioma = alCambiarIdioma
            )
        }
        composable("formulario") {
            PantallaFormulario(
                viewModel = viewModel,
                alGuardarClick = { navController.popBackStack() },
                alCambiarIdioma = alCambiarIdioma,
                alVolverClick = { navController.popBackStack() }
            )
        }
    }
}
