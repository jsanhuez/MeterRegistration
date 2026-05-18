package com.jsanhueza.prog0523.u1.meterregistration.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.PropaneTank
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jsanhueza.prog0523.u1.meterregistration.R
import com.jsanhueza.prog0523.u1.meterregistration.data.RegistroMedidor
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaLista(
    viewModel: MedidorViewModel,
    alAgregarClick: () -> Unit,
    alCambiarIdioma: () -> Unit
) {
    val registros by viewModel.todosLosRegistros.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.title_list), fontWeight = FontWeight.Bold) },
                actions = {
                    Button(
                        onClick = alCambiarIdioma,
                        modifier = Modifier
                            .padding(end = 8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        val flagIcon = if (stringResource(R.string.btn_language) == "EN") {
                            R.drawable.ic_flag_uk
                        } else {
                            R.drawable.ic_flag_spain
                        }
                        Icon(
                            painter = painterResource(id = flagIcon),
                            contentDescription = null,
                            tint = Color.Unspecified,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.btn_language),
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = alAgregarClick) {
                Icon(Icons.Default.Add, contentDescription = stringResource(R.string.btn_add))
            }
        }
    ) { padding ->
        if (registros.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.empty_list),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                items(registros) { registro ->
                    ElementoRegistro(registro)
                    HorizontalDivider()
                }
            }
        }
    }
}

@Composable
fun ElementoRegistro(registro: RegistroMedidor) {
    val context = LocalContext.current
    val locale = context.resources.configuration.locales[0]
    val formatoNumero = NumberFormat.getInstance(locale).apply {
        minimumFractionDigits = 0
        maximumFractionDigits = 3
    }
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        val (icono, etiqueta) = when (registro.tipo) {
            "AGUA" -> Icons.Default.WaterDrop to stringResource(R.string.type_water)
            "LUZ" -> Icons.Default.Lightbulb to stringResource(R.string.type_light)
            "GAS" -> Icons.Default.PropaneTank to stringResource(R.string.type_gas)
            // Fallback para datos antiguos o inesperados
            stringResource(R.string.type_water) -> Icons.Default.WaterDrop to stringResource(R.string.type_water)
            stringResource(R.string.type_light) -> Icons.Default.Lightbulb to stringResource(R.string.type_light)
            stringResource(R.string.type_gas) -> Icons.Default.PropaneTank to stringResource(R.string.type_gas)
            else -> Icons.Default.WaterDrop to registro.tipo
        }

        Icon(
            imageVector = icono,
            contentDescription = null,
            modifier = Modifier.size(32.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = etiqueta.uppercase(),
            modifier = Modifier.weight(1f),
            fontSize = 16.sp
        )
        Text(
            text = registro.valor.let { formatoNumero.format(it) } ?: "",
            modifier = Modifier.weight(1f),
            fontSize = 16.sp,
            textAlign = androidx.compose.ui.text.style.TextAlign.End
        )
        Spacer(modifier = Modifier.width(16.dp))
        Box(
            modifier = Modifier.width(100.dp),
            contentAlignment = Alignment.CenterEnd
        ) {
            Text(
                text = registro.fecha ?: "",
                fontSize = 16.sp
            )
        }
    }
}
