package com.example.petmovilapp.ui.screens.store

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class StoreItem(
    val id: Int,
    val name: String,
    val price: Double
)

@Composable
fun StoreScreen(
    items: List<StoreItem> = listOf(
        StoreItem(1, "Croquetas Premium", 50.0),
        StoreItem(2, "Juguete para perro", 25.0),
        StoreItem(3, "Arena para gato", 40.0)
    ),
    onItemClick: (StoreItem) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text("Tienda", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(items) { item ->
                Card(
                    onClick = { onItemClick(item) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(item.name, style = MaterialTheme.typography.bodyLarge)
                        Text("S/ ${item.price}", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
