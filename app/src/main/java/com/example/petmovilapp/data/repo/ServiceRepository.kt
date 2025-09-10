package com.example.petmovilapp.data.repo


import com.example.petmovilapp.data.domain.model.ServiceModel
import com.example.petmovilapp.data.local.dao.ServiceDao
import com.example.petmovilapp.data.local.entity.Service
import kotlinx.coroutines.flow.Flow

class ServiceRepository(private val dao: ServiceDao) {

    val services = dao.getAllServices()

    suspend fun addService(service: Service) {
        dao.insertService(service)
    }

    suspend fun updateService(service: Service) {
        dao.updateService(service)
    }

    suspend fun deleteService(service: Service) {
        dao.deleteService(service)
    }

    fun getAllServices() = services
}
