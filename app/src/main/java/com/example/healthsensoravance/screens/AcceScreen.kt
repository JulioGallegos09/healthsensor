package com.example.healthsensoravance.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AcceScreen(modifier: Modifier = Modifier) {
    var altoContraste by remember { mutableStateOf(false) }
    var feedbackHaptico by remember { mutableStateOf(true) }
    var tamanoTexto by remember { mutableStateOf(16f) } // sp base

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { Text("Accesibilidad", style = MaterialTheme.typography.headlineSmall) }

        item {
            Card {
                Column(Modifier.padding(16.dp)) {
                    Text("Tamaño de texto: ${tamanoTexto.toInt()}sp")
                    Spacer(Modifier.height(8.dp))
                    Slider(
                        value = tamanoTexto,
                        onValueChange = { tamanoTexto = it },
                        valueRange = 12f..22f
                    )
                    Text("Vista previa", fontSize = tamanoTexto.sp)
                }
            }
        }

        item {
            Card {
                Column(Modifier.padding(16.dp)) {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Alto contraste")
                        Switch(
                            checked = altoContraste,
                            onCheckedChange = { altoContraste = it }
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Feedback háptico")
                        Switch(
                            checked = feedbackHaptico,
                            onCheckedChange = { feedbackHaptico = it }
                        )
                    }
                }
            }
        }

        item {
            Card {
                Column(Modifier.padding(16.dp)) {
                    Text("Subtítulos y descripciones")
                    Spacer(Modifier.height(8.dp))
                    // Sin iconos ni llamadas al sistema aqui para aislar el problema
                    AssistChip(onClick = { /* abrir ajustes del SO */ }, label = { Text("Abrir ajustes del sistema") })
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AccesPreview() {
    MaterialTheme { AcceScreen() }
}