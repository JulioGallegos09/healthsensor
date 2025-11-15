package com.example.healthsensoravance.screens



import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun PerfilScreen(
    modifier: Modifier = Modifier,
    onEditPerfil: () -> Unit = {},
    onVerContactos: () -> Unit = {},
    onVerFichaMedica: () -> Unit = {},
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { PerfilHeader(onEditPerfil) }
        item { PerfilQuickActions(onVerContactos, onVerFichaMedica) }
        item { PerfilResumenSalud() }
        item { PerfilActividadReciente() }
    }
}

@Composable
private fun PerfilHeader(onEditPerfil: () -> Unit) {
    Card(shape = RoundedCornerShape(24.dp)) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = .1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Person, contentDescription = null)
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("Juan Pérez", style = MaterialTheme.typography.titleMedium)
                    Text(
                        "juan.perez@email.com",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onEditPerfil) {
                    Icon(Icons.Default.Edit, contentDescription = "Editar")
                }
            }
        }
    }
}

@Composable
private fun PerfilQuickActions(onVerContactos: () -> Unit, onVerFichaMedica: () -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        ElevatedCard(
            Modifier
                .weight(1f)
                .clickable { onVerContactos() }
        ) {
            Column(Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.Phone, contentDescription = null)
                Spacer(Modifier.height(8.dp))
                Text("Contactos de emergencia")
            }
        }
        ElevatedCard(
            Modifier
                .weight(1f)
                .clickable { onVerFichaMedica() }
        ) {
            Column(Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.Info, contentDescription = null)
                Spacer(Modifier.height(8.dp))
                Text("Ficha Médica / QR")
            }
        }
    }
}

@Composable
private fun PerfilResumenSalud() {
    Card(shape = RoundedCornerShape(20.dp)) {
        Column(Modifier.padding(16.dp)) {
            Text("Resumen de salud", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(12.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                ResumenKpi("Edad", "28")
                ResumenKpi("Peso", "72 kg")
                ResumenKpi("Altura", "178 cm")
            }
            Spacer(Modifier.height(8.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                ResumenKpi("Sangre", "O+")
                ResumenKpi("Alergias", "Penicilina")
                ResumenKpi("Cirugías", "2")
            }
        }
    }
}

@Composable
private fun ResumenKpi(titulo: String, valor: String) {
    Column {
        Text(
            titulo,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(valor, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun PerfilActividadReciente() {
    val items = listOf(
        "Se actualizó la ficha médica",
        "Nuevo recordatorio de medicamento creado",
        "Se exportó el QR de emergencia"
    )
    Card(shape = RoundedCornerShape(20.dp)) {
        Column(Modifier.padding(16.dp)) {
            Text("Actividad reciente", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            items.forEach { t ->
                ListItem(
                    headlineContent = {
                        Text(t, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    },
                    supportingContent = { Text("hoy", color = MaterialTheme.colorScheme.onSurfaceVariant) }
                )
                if (t != items.last()) Divider()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PerfilPreview() {
    MaterialTheme { PerfilScreen() }
}
