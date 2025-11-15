package com.example.healthsensoravance.screens



import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun DatosSaludScreen(
    modifier: Modifier = Modifier,
    onEditar: () -> Unit = {}
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { Text("Datos de salud", style = MaterialTheme.typography.headlineSmall) }

        item {
            Card {
                Column(Modifier.padding(16.dp)) {
                    SaludRow("Edad", "28 años")
                    Divider()
                    SaludRow("Peso", "72 kg")
                    Divider()
                    SaludRow("Altura", "178 cm")
                    Divider()
                    SaludRow("Tipo de sangre", "O+")
                }
            }
        }

        item {
            Card {
                Column(Modifier.padding(16.dp)) {
                    Text("Condiciones", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    Etiquetas(listOf("Asma", "Hipertensión"))
                    Spacer(Modifier.height(12.dp))
                    Text("Alergias", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    Etiquetas(listOf("Penicilina", "Maní"))
                }
            }
        }

        item {
            ExtendedFloatingActionButton(
                onClick = onEditar,
                icon = { Icon(Icons.Default.Edit, null) },
                text = { Text("Editar") }
            )
        }
    }
}

@Composable
private fun SaludRow(titulo: String, valor: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(titulo, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(valor, fontWeight = FontWeight.SemiBold)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Etiquetas(tags: List<String>) {
    androidx.compose.foundation.layout.FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        tags.forEach { t -> AssistChip(onClick = { }, label = { Text(t) }) }
    }
}

@Preview(showBackground = true)
@Composable
private fun DatosSaludPreview() {
    MaterialTheme { DatosSaludScreen() }
}
