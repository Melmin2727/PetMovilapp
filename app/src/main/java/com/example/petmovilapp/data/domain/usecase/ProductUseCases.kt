package com.example.petmovilapp.data.domain.usecase

import com.example.petmovilapp.data.domain.model.ProductModel
import com.example.petmovilapp.data.repo.ProductRepository


class AddProductUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke(product: ProductModel) = repository.insertProduct(product)
}

class DeleteProductUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke(product: ProductModel) = repository.deleteProduct(product)
}

class GetProductsUseCase(private val repository: ProductRepository) {
    operator fun invoke() = repository.getAllProducts()
}

class UpdateProductUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke(product: ProductModel) = repository.updateProduct(product)
}