package com.jsalas.conversor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = androidx.compose.ui.graphics.Color(0xFF2563EB),
                    primaryContainer = androidx.compose.ui.graphics.Color(0xFFDBEAFE)
                )
            ) {
                ConversorApp()
            }
        }
    }
}

@Composable
fun ConversorApp() {
    var input by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }
    var metroACm by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Conversor de Unidades",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold
            ),
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    label = { Text("Ingresa el valor") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (metroACm) "Metros → Centímetros" else "Centímetros → Metros",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Switch(
                        checked = metroACm,
                        onCheckedChange = { metroACm = it }
                    )
                }

                Button(
                    onClick = {
                        val valor = input.toDoubleOrNull()
                        resultado = if (valor != null) {
                            if (metroACm) {
                                "${valor * 100} cm"
                            } else {
                                "${valor / 100} m"
                            }
                        } else {
                            "Entrada inválida"
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Convertir")
                }

                if (resultado.isNotEmpty()) {
                    Text(
                        text = "Resultado: $resultado",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.Medium
                        ),
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }
    }
}