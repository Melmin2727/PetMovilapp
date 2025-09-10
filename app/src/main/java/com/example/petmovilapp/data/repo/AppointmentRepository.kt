package com.example.petmovilapp.data.repo

import com.example.petmovilapp.data.domain.model.AppointmentModel

import com.example.petmovilapp.data.local.dao.AppointmentDao
import com.example.petmovilapp.data.local.entity.Appointment
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AppointmentRepository(private val dao: AppointmentDao) {

    fun getAllAppointments(): Flow<List<AppointmentModel>> =
        dao.getAllAppointments().map { list -> list.map { it.toDomain() } }

    suspend fun getAppointmentById(id: Int): AppointmentModel? =
        dao.getAppointmentById(id)?.toDomain()

    suspend fun insertAppointment(appointment: AppointmentModel) =
        dao.insert(appointment.toEntity())

    suspend fun updateAppointment(appointment: AppointmentModel) =
        dao.update(appointment.toEntity())

    suspend fun deleteAppointment(appointment: AppointmentModel) =
        dao.delete(appointment.toEntity())

    // 🔄 Mappers

    // Entity -> Domain
    private fun Appointment.toDomain() =
        AppointmentModel(id, petId, serviceId, date, notes)

    // Domain -> Entity
    private fun AppointmentModel.toEntity() =
        Appointment(id, petId, serviceId, date, notes)
}
