package com.example.cantinapp.model
import com.google.firebase.Timestamp

data class Noticia(
    val idNoticia: String = "",
    val titulo: String = "",
    val contenido: String = "",
    val imagenUrl: String = "",
    val activa: Boolean = true,
    val fechaPublicacion: Timestamp? = null
)

