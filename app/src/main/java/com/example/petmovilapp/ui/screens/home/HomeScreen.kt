package com.example.petmovilapp.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onNavigateToPets: () -> Unit,
    onNavigateToServices: () -> Unit,
    onNavigateToAppointments: () -> Unit,
    onNavigateToStore: () -> Unit
) {
    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Bienvenido a PetMovilApp", style = MaterialTheme.typography.headlineMedium)

            Spacer(Modifier.height(16.dp))

            Button(onClick = onNavigateToPets, modifier = Modifier.fillMaxWidth()) {
                Text("Mascotas")
            }
            Spacer(Modifier.height(8.dp))
            Button(onClick = onNavigateToServices, modifier = Modifier.fillMaxWidth()) {
                Text("Servicios")
            }
            Spacer(Modifier.height(8.dp))
            Button(onClick = onNavigateToAppointments, modifier = Modifier.fillMaxWidth()) {
                Text("Citas")
            }
            Spacer(Modifier.height(8.dp))
            Button(onClick = onNavigateToStore, modifier = Modifier.fillMaxWidth()) {
                Text("Tienda")
            }
        }
    }
}
