package com.example.petmovilapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.petmovilapp.data.domain.model.ServiceModel
import com.example.petmovilapp.data.domain.usecase.AddServiceUseCase
import com.example.petmovilapp.data.domain.usecase.DeleteServiceUseCase
import com.example.petmovilapp.data.domain.usecase.GetServicesUseCase
import com.example.petmovilapp.data.domain.usecase.UpdateServiceUseCase

import kotlinx.coroutines.launch
class ServiceViewModel(
    private val getServicesUseCase: GetServicesUseCase,
    private val addServiceUseCase: AddServiceUseCase,
    private val updateServiceUseCase: UpdateServiceUseCase,
    private val deleteServiceUseCase: DeleteServiceUseCase
) : ViewModel() {

    val services = getServicesUseCase() // Flow de servicios

    fun addService(service: ServiceModel) {
        viewModelScope.launch { addServiceUseCase(service) }
    }

    fun updateService(service: ServiceModel) {
        viewModelScope.launch { updateServiceUseCase(service) }
    }

    fun deleteService(service: ServiceModel) {
        viewModelScope.launch { deleteServiceUseCase(service) }
    }
}

