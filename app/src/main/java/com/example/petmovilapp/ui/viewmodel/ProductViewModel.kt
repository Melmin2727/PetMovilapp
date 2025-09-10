package com.example.petmovilapp.ui.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.petmovilapp.data.domain.model.ProductModel
import com.example.petmovilapp.data.domain.usecase.AddProductUseCase
import com.example.petmovilapp.data.domain.usecase.DeleteProductUseCase
import com.example.petmovilapp.data.domain.usecase.GetProductsUseCase
import com.example.petmovilapp.data.domain.usecase.UpdateProductUseCase

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductViewModel(
    private val getProductsUseCase: GetProductsUseCase,
    private val addProductUseCase: AddProductUseCase,
    private val updateProductUseCase: UpdateProductUseCase,
    private val deleteProductUseCase: DeleteProductUseCase
) : ViewModel() {

    private val _products = MutableStateFlow<List<ProductModel>>(emptyList())
    val products: StateFlow<List<ProductModel>> = _products

    init {
        loadProducts()
    }

    private fun loadProducts() {
        viewModelScope.launch {
            getProductsUseCase().collect { list ->
                _products.value = list
            }
        }
    }

    fun addProduct(product: ProductModel) {
        viewModelScope.launch {
            addProductUseCase(product)
        }
    }

    fun updateProduct(product: ProductModel) {
        viewModelScope.launch {
            updateProductUseCase(product)
        }
    }

    fun deleteProduct(product: ProductModel) {
        viewModelScope.launch {
            deleteProductUseCase(product)
        }
    }
}
