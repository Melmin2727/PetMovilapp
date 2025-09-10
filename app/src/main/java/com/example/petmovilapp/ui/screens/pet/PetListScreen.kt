package com.example.petmovilapp.ui.screens.pet

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.petmovilapp.data.local.entity.Pet
import com.example.petmovilapp.ui.viewmodel.PetViewModel

@Composable
fun PetListScreen(
    viewModel: PetViewModel,
    onAddClick: () -> Unit
) {
    // 🔹 Obtener la lista de mascotas desde el ViewModel
    val pets = viewModel.pets.collectAsState(initial = emptyList()).value

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Mascotas", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(pets) { pet ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Nombre: ${pet.name}")
                        Text("Tipo: ${pet.type}")
                        Text("Raza: ${pet.breed}")
                        Text("Edad: ${pet.age}")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onAddClick, modifier = Modifier.fillMaxWidth()) {
            Text("Agregar Mascota")
        }
    }
}
