package com.example.cantinapp.model

import com.google.firebase.Timestamp


data class LineaPedido(
    val idProducto: String = "",
    val nombreProducto: String = "",
    val cantidad: Int = 0,
    val tamano: String = "",
    val conSuplementoQueso: Boolean = false,
    val precioUnitario: Double = 0.0,

    )

data class Pedido(
    val idPedido: String = "",
    val idUsuario: String = "",
    val nombreUsuario: String = "",
    val estado: String = "PENDIENTE",
    val metodoPago: String = "",
    val total: Double = 0.0,
    val notas: String = "",
    val fechaCreacion: Timestamp? = null,
    val lineas: List<LineaPedido> = emptyList()
)



