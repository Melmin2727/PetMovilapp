package com.example.petmovilapp.ui.screens.appointment

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.petmovilapp.data.local.entity.Pet
import com.example.petmovilapp.data.local.entity.Service

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppointmentFormScreen(
    pets: List<Pet>,
    services: List<Service>,
    onSaveClick: (petId: Int, serviceId: Int, date: String, notes: String) -> Unit,
    onCancelClick: () -> Unit
) {
    var selectedPetId by remember { mutableStateOf(pets.firstOrNull()?.id ?: -1) }
    var selectedServiceId by remember { mutableStateOf(services.firstOrNull()?.id ?: -1) }
    var date by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Nueva Cita", style = MaterialTheme.typography.headlineMedium)

        // Mascota Dropdown
        var petExpanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = petExpanded,
            onExpandedChange = { petExpanded = !petExpanded }
        ) {
            OutlinedTextField(
                value = pets.find { it.id == selectedPetId }?.name ?: "",
                onValueChange = {},
                label = { Text("Mascota") },
                readOnly = true,
                modifier = Modifier.fillMaxWidth(),
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = petExpanded) }
            )
            ExposedDropdownMenu(
                expanded = petExpanded,
                onDismissRequest = { petExpanded = false }
            ) {
                pets.forEach { pet ->
                    DropdownMenuItem(
                        text = { Text(pet.name) },
                        onClick = {
                            selectedPetId = pet.id
                            petExpanded = false
                        }
                    )
                }
            }
        }

        // Servicio Dropdown
        var serviceExpanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = serviceExpanded,
            onExpandedChange = { serviceExpanded = !serviceExpanded }
        ) {
            OutlinedTextField(
                value = services.find { it.id == selectedServiceId }?.name ?: "",
                onValueChange = {},
                label = { Text("Servicio") },
                readOnly = true,
                modifier = Modifier.fillMaxWidth(),
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = serviceExpanded) }
            )
            ExposedDropdownMenu(
                expanded = serviceExpanded,
                onDismissRequest = { serviceExpanded = false }
            ) {
                services.forEach { service ->
                    DropdownMenuItem(
                        text = { Text(service.name) },
                        onClick = {
                            selectedServiceId = service.id
                            serviceExpanded = false
                        }
                    )
                }
            }
        }

        // Fecha y Notas
        OutlinedTextField(
            value = date,
            onValueChange = { date = it },
            label = { Text("Fecha") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = notes,
            onValueChange = { notes = it },
            label = { Text("Notas") },
            modifier = Modifier.fillMaxWidth()
        )

        // Botones
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = onCancelClick, modifier = Modifier.weight(1f)) {
                Text("Cancelar")
            }
            Button(
                onClick = { onSaveClick(selectedPetId, selectedServiceId, date, notes) },
                modifier = Modifier.weight(1f)
            ) {
                Text("Guardar")
            }
        }
    }
}
