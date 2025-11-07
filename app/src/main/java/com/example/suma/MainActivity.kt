package com.example.suma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.suma.ui.theme.SumaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SumaTheme {
                SumaApp()
            }
        }
    }
}

@Composable
fun SumaApp(){
    val viewModel: SumaViewModel = viewModel()

    sumaScreen(
        valor1 = viewModel.valor1,
        valor2 = viewModel.valor2,
        resultado = viewModel.resultado,
        onValor1Change = { viewModel.onValor1Change(it) },
        onValor2Change = { viewModel.onValor2Change(it) },
        onSumarClick = { viewModel.sumar() }
    )
}

@Composable
fun sumaScreen(
    valor1: String,
    valor2: String,
    resultado: String,
    onValor1Change: (String) -> Unit,
    onValor2Change: (String) -> Unit,
    onSumarClick: () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = valor1,
            onValueChange = onValor1Change,
            label = { Text("Ingrese un número") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
            value = valor2,
            onValueChange = onValor2Change,
            label = { Text("Ingrese el número a sumar") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(10.dp))

        Button(
            onClick = onSumarClick
        ) {
            Text("Sumar")
        }

        Spacer(Modifier.height(16.dp))

        Text("Resultado: $resultado")
    }
}