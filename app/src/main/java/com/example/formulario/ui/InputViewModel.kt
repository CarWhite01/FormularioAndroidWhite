package com.example.formulario.ui

import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.formulario.R

class InputViewModel: ViewModel() {

    // ==========================================
    // ESTADOS DE LOS CAMPOS
    // ==========================================

    // 1. Campo Nombre
    var nameField by mutableStateOf(FieldInput())
    val nameErrorStatus by derivedStateOf { validateName(nameField.valor) }

    // 2. Campo Correo (Preparado para cuando agregues el UI)
    var emailField by mutableStateOf(FieldInput())
    val emailErrorStatus by derivedStateOf { validateEmail(emailField.valor) }

    // ==========================================
    // FUNCIONES DE VALIDACIÓN
    // ==========================================

    fun validateName(name: String): ErrorStatus {
        return when {
            name.trim().isEmpty() -> {
                ErrorStatus(true, UIText.RecursoCadena(R.string.requerido))
            }
            else -> {
                ErrorStatus(false)
            }
        }
    }

    // Tu función de validación de correo integrada aquí
    fun validateEmail(email: String): ErrorStatus {
        val emailPattern = Regex("[a-zA-Z\\d._-]+@[a-z]+\\.+[a-z]+")
        return when {
            email.trim().isEmpty() -> {
                ErrorStatus(isError = true, errorMessage = UIText.RecursoCadena(R.string.requerido))
            }
            !email.trim().matches(emailPattern) -> {
                // Asumo que R.string.email es tu mensaje de "Formato de correo inválido"
                ErrorStatus(true, UIText.RecursoCadena(R.string.email))
            }
            else -> {
                ErrorStatus(false)
            }
        }
    }
}