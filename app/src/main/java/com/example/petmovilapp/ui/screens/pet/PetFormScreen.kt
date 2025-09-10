package com.example.petmovilapp.ui.screens.pet

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.petmovilapp.data.domain.model.PetModel
import com.example.petmovilapp.data.local.entity.Pet
import com.example.petmovilapp.ui.viewmodel.PetViewModel

@Composable
fun PetFormScreen(
    viewModel: PetViewModel,
    onSave: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("") }
    var breed by remember { mutableStateOf("") }
    var ageText by remember { mutableStateOf("") }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Registrar Mascota", style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(16.dp))

            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nombre") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = type, onValueChange = { type = it }, label = { Text("Tipo") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = breed, onValueChange = { breed = it }, label = { Text("Raza") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = ageText, onValueChange = { ageText = it }, label = { Text("Edad") }, modifier = Modifier.fillMaxWidth())

            Spacer(Modifier.height(16.dp))
            Button(
                onClick = {
                    val age = ageText.toIntOrNull() ?: 0
                    viewModel.addPet(
                        Pet(
                            name = name,
                            type = type,
                            breed = breed,
                            age = age,
                            ownerId = "defaultUser"
                        )
                    )
                    onSave()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar")
            }
        }
    }
}

