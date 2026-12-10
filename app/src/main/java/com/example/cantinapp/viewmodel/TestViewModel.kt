package com.example.cantinapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.cantinapp.data.ProductoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class TestData (val name:String, val isLoading: Boolean = false)

class TestViewModel : ViewModel() {
    private val repo :ProductoRepository = ProductoRepository()
    private val _uiState = MutableStateFlow(TestData(""))

    val uiState : StateFlow<TestData> = _uiState.asStateFlow()


    suspend fun obtenerLista() {

        _uiState.update {
            it.copy(name = repo.obtenerProductos().get(0).nombre) }

    }

}