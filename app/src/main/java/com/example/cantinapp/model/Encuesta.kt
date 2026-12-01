package com.example.cantinapp.model
import com.google.firebase.Timestamp



data class Encuesta(
    val idEncuesta: String = "",
    val pregunta: String = "",
    val opciones: List<OpcionEncuesta> = emptyList(),
    val activa: Boolean = true,
    val fechaCreacion: Timestamp? = null,
    val usuariosQueVotaron: List<String> = emptyList()
)

data class OpcionEncuesta(
    val texto: String = "",
    val votos: Int = 0,
)