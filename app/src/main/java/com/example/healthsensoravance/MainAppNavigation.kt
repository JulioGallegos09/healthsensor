package com.example.healthsensoravance

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.healthsensoravance.components.MainAppLayout
import com.example.healthsensoravance.screens.* // Importa todas tus pantallas


@Composable
fun MainAppNavigation() {
    val nestedNavController = rememberNavController()

    MainAppLayout(navController = nestedNavController) { padding ->

        NavHost(
            navController = nestedNavController,
            startDestination = Routes.PRONOSTICO
        ) {

            composable(Routes.PRONOSTICO) {
                PronosticoScreen(nestedNavController, padding)
            }
            composable(Routes.OPCIONES) {
                OpcionesScreen(nestedNavController, padding)
            }
            composable(Routes.CONFIGURACION) {
                ConfiguracionScreen(nestedNavController, padding)
            }

            composable(Routes.FICHA_MEDICA) {
                FichaMedicaScreen(nestedNavController, padding)
            }
            composable(Routes.RECORDATORIOS) {
                RecordatoriosScreen(nestedNavController, padding)
            }
            composable(Routes.QR) {
                QR(nestedNavController)
            }
            composable(Routes.SyncData) {
                SincronizarDScreen(nestedNavController, padding)
            }
            composable(Routes.REGISTROS) {
                RegistrosScreen(nestedNavController, padding)
            }
            composable(Routes.ACCESIBILIDAD) {
                AcceScreen(nestedNavController, padding)
            }
            composable(Routes.PERFIL) {
                PerfilScreen(modifier = Modifier)
            }
            composable(Routes.DATOS_SALUD) {
                DatosSaludScreen()
            }
            composable(Routes.SOPORTE) {
                SoporteScreen()
            }
            composable(Routes.LECTURA_GLUCOSE) {
                LecturaGlucosaScreen(nestedNavController, padding)
            }

        }
    }
}
