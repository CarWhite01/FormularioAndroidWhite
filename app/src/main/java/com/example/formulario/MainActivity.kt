package com.example.formulario // Deja tu package original

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.formulario.ui.theme.FormularioTheme
// Asegúrate de importar tu InputPreview
import com.example.formulario.ui.theme.InputPreview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FormularioTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    // ¡AQUÍ ESTÁ LA MAGIA! 🪄
                    // Borramos el Greeting y ponemos tu formulario
                    InputPreview()

                }
            }
        }
    }
}