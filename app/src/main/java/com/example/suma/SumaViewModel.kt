package com.example.suma

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class SumaViewModel : ViewModel() {
    var valor1 by mutableStateOf("")
        private set
    var valor2 by mutableStateOf("")
        private set
    var resultado by mutableStateOf("")
        private set
    fun onValor1Change(nuevoValor: String){
        valor1 = nuevoValor
    }

    fun onValor2Change(nuevoValor: String){
        valor2 = nuevoValor
    }

    fun sumar(){
        val num1 = valor1.toDoubleOrNull()
        val num2 = valor2.toDoubleOrNull()

        resultado = if (num1 != null && num2 != null) {
            (num1 + num2).toString()
        } else {
            "Entrada Inválida"
        }
    }
}