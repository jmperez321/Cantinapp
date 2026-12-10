package com.example.cantinapp

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cantinapp.data.ProductoRepository
import com.example.cantinapp.model.Producto
import com.example.cantinapp.ui.theme.CantinappTheme
import com.example.cantinapp.viewmodel.TestViewModel
import kotlinx.coroutines.launch
import kotlin.math.log

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            CantinappTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TestData(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding).absoluteOffset(20.dp,20.dp)
                    )
                }
            }
        }
    }
}


@Composable
fun TestData(name: String, modifier: Modifier = Modifier) {
    val viewmodel: TestViewModel = viewModel()
    val coroutineScope = rememberCoroutineScope()
    val uiState by viewmodel.uiState.collectAsStateWithLifecycle()

    Button(modifier = modifier,onClick = {
        Log.v("","prueba")
        coroutineScope.launch {
            viewmodel.obtenerLista()
        }
    }) { }


    Text(
        text = "Hello $name! ${uiState.name}",
        modifier = modifier
    )
}
/*@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}*/

/*
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CantinappTheme {
        Greeting("Android")
    }
}*/
