package com.example.formulario.ui.theme

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.formulario.ui.ErrorStatus
import com.example.formulario.ui.FieldInput
import com.example.formulario.ui.InputViewModel

// ==========================================
// 1. COMPONENTE REUTILIZABLE (TextField)
// ==========================================
@Composable
fun OutlinedTextFieldWithSate(
    modifier: Modifier = Modifier,
    label: String,
    fieldInput: FieldInput,
    errorStatus: ErrorStatus,
    keyboardOptions: KeyboardOptions,
    isPasswordField: Boolean = false,
    keyBoardAction: KeyboardActions = KeyboardActions.Default,
    onValueChange: (String) -> Unit
) {
    var passwordVisibility by remember { mutableStateOf(false) }

    OutlinedTextField(
        modifier = modifier,
        value = fieldInput.valor,
        onValueChange = { onValueChange(it) },
        label = { Text(text = label, style = MaterialTheme.typography.bodyMedium) },
        singleLine = true,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyBoardAction,
        isError = fieldInput.hasInterected && errorStatus.isError,
        supportingText = {
            if (fieldInput.hasInterected && errorStatus.isError) {
                errorStatus.errorMessage?.let { uiText ->
                    Text(
                        text = uiText.asString(LocalContext.current),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    )
}

// ==========================================
// 2. PANTALLA PRINCIPAL DEL FORMULARIO
// ==========================================
@Preview(showBackground = true)
@Composable
fun InputPreview() {
    val context = LocalContext.current
    val inputViewModel: InputViewModel = viewModel()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                onClick = {
                    // Validamos ambos campos al dar clic
                    val hayErrorNombre = inputViewModel.nameErrorStatus.isError
                    val hayErrorCorreo = inputViewModel.emailErrorStatus.isError

                    if (hayErrorNombre || hayErrorCorreo) {
                        inputViewModel.nameField = inputViewModel.nameField.copy(hasInterected = true)
                        inputViewModel.emailField = inputViewModel.emailField.copy(hasInterected = true)

                        context.showToast("Revisa los errores en el formulario")
                        return@Button
                    } else {
                        context.showToast("¡Correcto! Formulario enviado.")
                    }
                }
            ) {
                Text(text = "Enviar")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            item {
                // =====================================
                // CAMPO 1: NOMBRE
                // =====================================
                OutlinedTextFieldWithSate(
                    modifier = Modifier.fillMaxWidth(),
                    label = "Ingresa Nombre",
                    fieldInput = inputViewModel.nameField,
                    errorStatus = inputViewModel.nameErrorStatus,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text,
                        capitalization = KeyboardCapitalization.Words,
                        imeAction = ImeAction.Next
                    )
                ) { nuevoTexto ->
                    inputViewModel.nameField = inputViewModel.nameField.copy(
                        valor = nuevoTexto,
                        hasInterected = true
                    )
                }

                // Un espacio visual para que no se peguen los campos
                Spacer(modifier = Modifier.height(16.dp))

                // =====================================
                // CAMPO 2: CORREO
                // =====================================
                OutlinedTextFieldWithSate(
                    modifier = Modifier.fillMaxWidth(),
                    label = "Ingresa Correo",
                    fieldInput = inputViewModel.emailField,
                    errorStatus = inputViewModel.emailErrorStatus,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Done
                    )
                ) { nuevoTexto ->
                    inputViewModel.emailField = inputViewModel.emailField.copy(
                        valor = nuevoTexto,
                        hasInterected = true
                    )
                }
            }
        }
    }
}

// ==========================================
// 3. FUNCIONES DE EXTENSIÓN (Utilidades)
// ==========================================
fun Context.showToast(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_LONG).show()
}