package com.example.healthsensoravance.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun SoporteScreen(
    modifier: Modifier = Modifier,
    onAbrirFAQ: () -> Unit = {},
    onContactarChat: () -> Unit = {},
    onEnviarCorreo: () -> Unit = {},
    onReportarBug: () -> Unit = {},
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Text("Soporte y ayuda", style = MaterialTheme.typography.headlineSmall) }

        item {
            SoporteItem(
                icon = { Icon(Icons.Default.Info, null) },
                titulo = "Preguntas frecuentes",
                desc = "Encuentra respuestas rápidas a las dudas comunes.",
                onClick = onAbrirFAQ
            )
        }
        item {
            SoporteItem(
                icon = { Icon(Icons.Default.Chat, null) },
                titulo = "Chat con soporte",
                desc = "Conversa con un agente para resolver tu problema.",
                onClick = onContactarChat
            )
        }
        item {
            SoporteItem(
                icon = { Icon(Icons.Default.Email, null) },
                titulo = "Enviar correo",
                desc = "Describe tu incidencia y adjunta capturas.",
                onClick = onEnviarCorreo
            )
        }
        item {
            SoporteItem(
                icon = { Icon(Icons.Default.BugReport, null) },
                titulo = "Reportar un problema",
                desc = "Cuéntanos qué falló para poder arreglarlo.",
                onClick = onReportarBug
            )
        }

        item {
            Spacer(Modifier.height(8.dp))
            Text("Información", style = MaterialTheme.typography.titleMedium)
            ListItem(
                headlineContent = { Text("Versión de la app") },
                supportingContent = { Text("1.0.0") }
            )
        }
    }
}

@Composable
private fun SoporteItem(
    icon: @Composable (() -> Unit)?,
    titulo: String,
    desc: String,
    onClick: () -> Unit
) {
    ElevatedCard(
        Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        ListItem(
            leadingContent = icon,
            headlineContent = { Text(titulo) },
            supportingContent = { Text(desc) }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SoportePreview() {
    MaterialTheme { SoporteScreen() }
}
