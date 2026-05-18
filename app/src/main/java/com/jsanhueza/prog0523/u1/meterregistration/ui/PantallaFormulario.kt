package com.jsanhueza.prog0523.u1.meterregistration.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jsanhueza.prog0523.u1.meterregistration.R
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaFormulario(
    viewModel: MedidorViewModel,
    alGuardarClick: () -> Unit,
    alCambiarIdioma: () -> Unit,
    alVolverClick: () -> Unit
) {
    var valorText by remember { mutableStateOf("") }
    var fechaText by remember { mutableStateOf("") }
    var mostrarDatePicker by remember { mutableStateOf(false) }
    
    val opcionesTipo = listOf(
        "AGUA",
        "LUZ",
        "GAS"
    )
    val (tipoSeleccionado, alSeleccionarTipo) = remember { mutableStateOf(opcionesTipo[0]) }

    if (mostrarDatePicker) {
        val datePickerState = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = { mostrarDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                        fechaText = formatter.format(Date(millis))
                    }
                    mostrarDatePicker = false
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDatePicker = false }) {
                    Text(stringResource(android.R.string.cancel))
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.title_form), fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = alVolverClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null
                        )
                    }
                },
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
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = valorText,
                onValueChange = { newValue ->
                    if (newValue.all { it.isDigit() || it == '.' }) {
                        valorText = newValue
                    }
                },
                label = { Text(stringResource(R.string.label_meter_value)) },
                placeholder = { Text(stringResource(R.string.hint_value)) },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = fechaText,
                onValueChange = { },
                label = { Text(stringResource(R.string.label_date)) },
                placeholder = { Text(stringResource(R.string.hint_date)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { mostrarDatePicker = true },
                enabled = false,
                colors = OutlinedTextFieldDefaults.colors(
                    disabledTextColor = MaterialTheme.colorScheme.onSurface,
                    disabledBorderColor = MaterialTheme.colorScheme.outline,
                    disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    disabledPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = stringResource(R.string.label_meter_type),
                modifier = Modifier.align(Alignment.Start),
                fontSize = 16.sp
            )
            
            Column(Modifier.selectableGroup().align(Alignment.Start)) {
                opcionesTipo.forEach { tipoId ->
                    val texto = when(tipoId) {
                        "AGUA" -> stringResource(R.string.type_water)
                        "LUZ" -> stringResource(R.string.type_light)
                        "GAS" -> stringResource(R.string.type_gas)
                        else -> tipoId
                    }
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .selectable(
                                selected = (tipoId == tipoSeleccionado),
                                onClick = { alSeleccionarTipo(tipoId) },
                                role = Role.RadioButton
                            )
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = (tipoId == tipoSeleccionado),
                            onClick = null
                        )
                        Text(
                            text = texto,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(start = 16.dp)
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = {
                    val valor = valorText.toDoubleOrNull()
                    if (valor != null && fechaText.isNotEmpty()) {
                        viewModel.guardarRegistro(tipoSeleccionado, valor, fechaText)
                        alGuardarClick()
                    }
                },
                modifier = Modifier.fillMaxWidth(0.7f),
                enabled = valorText.isNotEmpty() && fechaText.isNotEmpty(),
                shape = MaterialTheme.shapes.extraLarge
            ) {
                Text(stringResource(R.string.btn_save))
            }
        }
    }
}
