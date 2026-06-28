package com.example.consultoriodental.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface DentistaDao {

    @Insert
    suspend fun registrarDentista(dentista: Dentista)

    @Query("SELECT * FROM dentistas WHERE correo = :correo LIMIT 1")
    suspend fun buscarPorCorreo(correo: String): Dentista?
}