package com.example.petmovilapp.data.domain.usecase

import com.example.petmovilapp.data.domain.model.AppointmentModel
import com.example.petmovilapp.data.repo.AppointmentRepository


class AddAppointmentUseCase(private val repository: AppointmentRepository) {
    suspend operator fun invoke(appointment: AppointmentModel) = repository.insertAppointment(appointment)
}

class DeleteAppointmentUseCase(private val repository: AppointmentRepository) {
    suspend operator fun invoke(appointment: AppointmentModel) = repository.deleteAppointment(appointment)
}

class GetAppointmentsUseCase(private val repository: AppointmentRepository) {
    operator fun invoke() = repository.getAllAppointments()
}

class UpdateAppointmentUseCase(private val repository: AppointmentRepository) {
    suspend operator fun invoke(appointment: AppointmentModel) = repository.updateAppointment(appointment)
}