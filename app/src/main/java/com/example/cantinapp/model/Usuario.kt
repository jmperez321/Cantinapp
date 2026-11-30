package com.example.cantinapp.model

import com.google.firebase.Timestamp

data class Usuario(
    val apellidos: String = "",
    val email: String = "",
    val estado: Boolean = true,
    val favoritos: List<String> = emptyList(),
    val fechaRegistro: Timestamp? = null,
    val idUsuario: String = "",
    val nombre: String = "",
    val rol: String = ""
)
