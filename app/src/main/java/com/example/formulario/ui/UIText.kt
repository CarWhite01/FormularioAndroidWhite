package com.example.formulario.ui // Asegúrate de que este sea tu package correcto

import android.content.Context
import androidx.annotation.StringRes

sealed class UIText {

    // Tu clase en español
    data class CadenaDinamica(val value: String) : UIText()

    // Tu clase para los R.string
    class RecursoCadena(@param:StringRes val resId: Int, vararg val args: Any) : UIText()

    // La función que extrae el texto (sin @Composable)
    fun asString(context: Context): String {
        return when (this) {
            is CadenaDinamica -> value
            is RecursoCadena -> context.getString(resId, *args)
        }
    }
}