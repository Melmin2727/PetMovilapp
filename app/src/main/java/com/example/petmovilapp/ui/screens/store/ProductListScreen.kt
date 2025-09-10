package com.example.petmovilapp.ui.screens.store


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.petmovilapp.data.domain.model.ProductModel
import com.example.petmovilapp.ui.viewmodel.ProductViewModel


@Composable
fun ProductListScreen(
    viewModel: ProductViewModel,
    onAddClick: () -> Unit
) {
    val products by viewModel.products.collectAsState()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Text("+")
            }
        }
    ) { padding ->
        LazyColumn(
            contentPadding = padding,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            items(products) { product ->
                ProductItem(product = product, onDelete = { viewModel.deleteProduct(product) })
            }
        }
    }
}

@Composable
fun ProductItem(product: ProductModel, onDelete: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(text = product.name, style = MaterialTheme.typography.titleMedium)
            Text(text = product.description)
            Text(text = "Precio: $${product.price}")
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = onDelete) {
                Text("Eliminar")
            }
        }
    }
}