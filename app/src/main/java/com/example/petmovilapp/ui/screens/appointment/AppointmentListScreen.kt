package com.example.petmovilapp.ui.screens.appointment

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.petmovilapp.data.local.entity.Pet
import com.example.petmovilapp.data.local.entity.Service
import com.example.petmovilapp.ui.viewmodel.AppointmentViewModel

@Composable
fun AppointmentListScreen(
    viewModel: AppointmentViewModel,
    pets: List<Pet>,        // Room entity
    services: List<Service>, // Room entity
    onAddClick: () -> Unit
) {
    val appointments = viewModel.appointments.collectAsState().value

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Citas", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(appointments) { appointment ->
                val petName = pets.find { it.id == appointment.petId }?.name ?: "Desconocido"
                val serviceName = services.find { it.id == appointment.serviceId }?.name ?: "Desconocido"

                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Mascota: $petName")
                        Text("Servicio: $serviceName")
                        Text("Fecha: ${appointment.date}")
                        Text("Notas: ${appointment.notes}")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onAddClick, modifier = Modifier.fillMaxWidth()) {
            Text("Agregar cita")
        }
    }
}
