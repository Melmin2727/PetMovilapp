package com.example.petmovilapp.data.repo

import com.example.petmovilapp.data.domain.model.ProductModel
import com.example.petmovilapp.data.local.dao.ProductDao
import com.example.petmovilapp.data.local.entity.Product
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ProductRepository(private val dao: ProductDao) {

    fun getAllProducts(): Flow<List<ProductModel>> =
        dao.getAllProducts().map { list -> list.map { it.toDomain() } }

    suspend fun getProductById(id: Int): ProductModel? =
        dao.getProductById(id)?.toDomain()

    suspend fun insertProduct(product: ProductModel) =
        dao.insert(product.toEntity())

    suspend fun updateProduct(product: ProductModel) =
        dao.update(product.toEntity())

    suspend fun deleteProduct(product: ProductModel) =
        dao.delete(product.toEntity())

    // 🔄 Mappers

    // Entity -> Domain
    private fun Product.toDomain() =
        ProductModel(id, name, description, price, stock)

    // Domain -> Entity
    private fun ProductModel.toEntity() =
        Product(id, name, description, price, stock)
}
