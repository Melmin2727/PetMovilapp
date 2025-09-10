package com.example.petmovilapp.data.domain.usecase

import com.example.petmovilapp.data.domain.model.ServiceModel
import com.example.petmovilapp.data.local.entity.Service
import com.example.petmovilapp.data.repo.ServiceRepository

class AddServiceUseCase(private val repository: ServiceRepository) {
    suspend operator fun invoke(serviceModel: ServiceModel) {
        val entity = Service(
            id = serviceModel.id,
            name = serviceModel.name,
            description = serviceModel.description,
            price = serviceModel.price
        )
        repository.addService(entity) // 👈 aquí usamos addService
    }
}


class UpdateServiceUseCase(private val repository: ServiceRepository) {
    suspend operator fun invoke(serviceModel: ServiceModel) {
        val entity = Service(
            id = serviceModel.id,
            name = serviceModel.name,
            description = serviceModel.description,
            price = serviceModel.price
        )
        repository.updateService(entity)
    }
}

class DeleteServiceUseCase(private val repository: ServiceRepository) {
    suspend operator fun invoke(serviceModel: ServiceModel) {
        val entity = Service(
            id = serviceModel.id,
            name = serviceModel.name,
            description = serviceModel.description,
            price = serviceModel.price
        )
        repository.deleteService(entity)
    }
}

class GetServicesUseCase(private val repository: ServiceRepository) {
    operator fun invoke() = repository.getAllServices()
}
