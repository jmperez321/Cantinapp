package com.example.cantinapp.model

data class Producto(
    val idProducto: String = "",
    val nombre: String = "",
    val precioPequeno: Double = 0.0,
    val precioGrande: Double = 0.0,
    val activo: Boolean = true,
    val descripcion: String = "",
    val esBocadilloDiaOp1: Boolean = false,
    val esBocadilloDiaOp2: Boolean = false,
    val esPremium: Boolean = false,
    val stockDiario: Int = 0,
    val imagenUrl: String = "",
    val diasSemana: List<String> = emptyList(),
    val alergenos: List<String> = emptyList()
)



