package com.example.petmovilapp.ui.screens.service

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.petmovilapp.data.domain.model.ServiceModel
import com.example.petmovilapp.ui.viewmodel.ServiceViewModel

@Composable
fun ServiceListScreen(
    viewModel: ServiceViewModel,
    onAddClick: () -> Unit
) {
    val services = viewModel.services.collectAsState(initial = emptyList()).value

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Servicios", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(services) { service ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Nombre: ${service.name}")
                        Text("Descripción: ${service.description}")
                        Text("Precio: S/. ${service.price}")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onAddClick, modifier = Modifier.fillMaxWidth()) {
            Text("Agregar Servicio")
        }
    }
}
