package com.example.petmovilapp.ui.screens.service

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.petmovilapp.data.domain.model.ServiceModel
import com.example.petmovilapp.ui.viewmodel.ServiceViewModel

@Composable
fun ServiceFormScreen(
    viewModel: ServiceViewModel,
    onSave: () -> Unit,
    onCancel: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var priceText by remember { mutableStateOf("") }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Registrar Servicio", style = MaterialTheme.typography.headlineMedium)

            Spacer(Modifier.height(16.dp))
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Descripción") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = priceText,
                onValueChange = { priceText = it },
                label = { Text("Precio") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))
            Row {
                Button(
                    onClick = {
                        val price = priceText.toDoubleOrNull() ?: 0.0
                        viewModel.addService(
                            ServiceModel(
                                id = 0, // Room generará automáticamente si usas Entity
                                name = name,
                                description = description,
                                price = price
                            )
                        )
                        onSave()
                    },
                    modifier = Modifier.weight(1f)
                ) { Text("Guardar") }

                Spacer(Modifier.width(8.dp))
                OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f)) {
                    Text("Cancelar")
                }
            }
        }
    }
}
