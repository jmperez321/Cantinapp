package com.example.cantinapp.data

import android.util.Log
import com.example.cantinapp.model.Producto
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class ProductoRepository {


    val db = FirebaseFirestore.getInstance()

    suspend fun obtenerProductos(): List<Producto> {
        return try {
            db.collection("productos")
                .get()
                .await()
                .toObjects(Producto::class.java)
        } catch (e: Exception) {
            Log.e("ProductoRepository", "Error al obtener los productos", e)
            emptyList()
        }
    }

}