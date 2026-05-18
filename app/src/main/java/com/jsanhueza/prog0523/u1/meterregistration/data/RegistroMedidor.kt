package com.jsanhueza.prog0523.u1.meterregistration.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "registros_medidores")
data class RegistroMedidor(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val tipo: String, // Agua, Luz, Gas
    val valor: Double,
    val fecha: String
)
