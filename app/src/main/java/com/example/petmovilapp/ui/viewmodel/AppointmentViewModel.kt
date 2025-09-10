package com.example.petmovilapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.petmovilapp.data.domain.model.AppointmentModel
import com.example.petmovilapp.data.domain.usecase.AddAppointmentUseCase
import com.example.petmovilapp.data.domain.usecase.DeleteAppointmentUseCase
import com.example.petmovilapp.data.domain.usecase.GetAppointmentsUseCase
import com.example.petmovilapp.data.domain.usecase.UpdateAppointmentUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AppointmentViewModel(
    private val getAppointmentsUseCase: GetAppointmentsUseCase,
    private val addAppointmentUseCase: AddAppointmentUseCase,
    private val updateAppointmentUseCase: UpdateAppointmentUseCase,
    private val deleteAppointmentUseCase: DeleteAppointmentUseCase
) : ViewModel() {

    private val _appointments = MutableStateFlow<List<AppointmentModel>>(emptyList())
    val appointments: StateFlow<List<AppointmentModel>> = _appointments

    init {
        loadAppointments()
    }

    private fun loadAppointments() {
        viewModelScope.launch {
            getAppointmentsUseCase().collect { list ->
                _appointments.value = list
            }
        }
    }

    // Función nueva que recibe directamente los campos desde el formulario
    fun addAppointment(petId: Int, serviceId: Int, date: String, notes: String) {
        viewModelScope.launch {
            val newAppointment = AppointmentModel(
                id = 0, // Room o tu fuente de datos puede autogenerar ID
                petId = petId,
                serviceId = serviceId,
                date = date,
                notes = notes
            )
            addAppointmentUseCase(newAppointment)
        }
    }

    fun updateAppointment(appointment: AppointmentModel) {
        viewModelScope.launch {
            updateAppointmentUseCase(appointment)
        }
    }

    fun deleteAppointment(appointment: AppointmentModel) {
        viewModelScope.launch {
            deleteAppointmentUseCase(appointment)
        }
    }
}
