package com.jsanhueza.prog0523.u1.meterregistration.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.jsanhueza.prog0523.u1.meterregistration.data.MedidorDao
import com.jsanhueza.prog0523.u1.meterregistration.data.RegistroMedidor
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MedidorViewModel(private val medidorDao: MedidorDao) : ViewModel() {

    val todosLosRegistros: StateFlow<List<RegistroMedidor>> =
        medidorDao.obtenerTodos().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun guardarRegistro(tipo: String, valor: Double, fecha: String) {
        viewModelScope.launch {
            val nuevoRegistro = RegistroMedidor(tipo = tipo, valor = valor, fecha = fecha)
            medidorDao.insertarRegistro(nuevoRegistro)
        }
    }
}

class MedidorViewModelFactory(private val medidorDao: MedidorDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MedidorViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MedidorViewModel(medidorDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
