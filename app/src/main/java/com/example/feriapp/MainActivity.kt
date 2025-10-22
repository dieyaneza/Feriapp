package com.example.feriapp.ui.theme

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: android.os.Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppFeria() // Llama al Navegador
        }
    }
}

@Composable
fun AppFeria() {
    Navegador() // Llama al componente Navegador
}