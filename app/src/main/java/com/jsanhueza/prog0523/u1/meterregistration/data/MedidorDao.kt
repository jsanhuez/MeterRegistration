package com.jsanhueza.prog0523.u1.meterregistration.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MedidorDao {
    @Query("SELECT * FROM registros_medidores ORDER BY fecha DESC")
    fun obtenerTodos(): Flow<List<RegistroMedidor>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarRegistro(registro: RegistroMedidor)
}
