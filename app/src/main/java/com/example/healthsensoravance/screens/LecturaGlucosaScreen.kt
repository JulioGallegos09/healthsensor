package com.example.healthsensoravance.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Nfc
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.healthsensoravance.components.BaseContentScreen

@Composable
fun LecturaGlucosaScreen(
    navController: NavHostController? = null,               // opcional por si luego quieres navegar
    paddingValues: PaddingValues = PaddingValues(0.dp),
    onIniciarLectura: () -> Unit = {},                     // aquí conectas NFC en el futuro
    onCancelarLectura: () -> Unit = {}                     // si quieres cancelar el modo lector
) {
    // Estados de ejemplo: luego los puedes manejar desde un ViewModel
    var isLeyendo by remember { mutableStateOf(false) }
    var ultimoValor by remember { mutableStateOf<String?>(null) }
    var estadoMensaje by remember { mutableStateOf<String?>(null) }
    var nivelRiesgo by remember { mutableStateOf<String?>(null) }

    BaseContentScreen(
        title = "Lectura de glucosa",
        paddingValues = paddingValues
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Sección principal con icono e instrucciones
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.Nfc,
                        contentDescription = "Lectura NFC de glucosa",
                        modifier = Modifier.size(48.dp)
                    )
                    Text(
                        text = if (isLeyendo)
                            "Acerca el teléfono al parche de glucosa para leer los datos..."
                        else
                            "Cuando estés listo, inicia la lectura y acerca el teléfono al parche NFC.",
                        textAlign = TextAlign.Center,
                        fontSize = 14.sp
                    )
                }
            }

            // Botones de acción
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    modifier = Modifier.weight(1f),
                    onClick = {
                        isLeyendo = true
                        estadoMensaje = "Esperando datos del parche..."
                        onIniciarLectura()
                    },
                    enabled = !isLeyendo
                ) {
                    Icon(
                        imageVector = Icons.Default.Nfc,
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Iniciar lectura")
                }

                OutlinedButton(
                    modifier = Modifier.weight(1f),
                    onClick = {
                        isLeyendo = false
                        estadoMensaje = "Lectura cancelada."
                        onCancelarLectura()
                    },
                    enabled = isLeyendo
                ) {
                    Text("Cancelar")
                }
            }

            // Estado de lectura / mensaje
            if (estadoMensaje != null) {
                AssistChip(
                    onClick = { /* podrías mostrar más info */ },
                    label = { Text(estadoMensaje!!) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null
                        )
                    }
                )
            }

            // Resultado de glucosa (mock por ahora)
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.HealthAndSafety,
                            contentDescription = "Resultado de glucosa"
                        )
                        Text(
                            text = "Última lectura",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    if (ultimoValor != null) {
                        Text(
                            text = "${ultimoValor} mg/dL",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )
                        if (nivelRiesgo != null) {
                            Text(
                                text = "Estado: $nivelRiesgo",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    } else {
                        Text(
                            text = "Aún no se ha registrado ninguna lectura.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            // Instrucciones accesibles y claras
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Pasos para la lectura:",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text("1. Asegúrate de que el NFC esté activado en tu teléfono.")
                    Text("2. Presiona \"Iniciar lectura\".")
                    Text("3. Acerca la parte trasera del teléfono al parche de glucosa.")
                    Text("4. Espera a que la aplicación muestre el valor de glucosa.")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LecturaGlucosaPreview() {
    MaterialTheme {
        LecturaGlucosaScreen()
    }
}
