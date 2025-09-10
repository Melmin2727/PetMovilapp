package com.example.petmovilapp.data.domain.model
data class AppointmentModel(
    val id: Int,
    val petId: Int,
    val serviceId: Int,
    val date: String,
    val notes: String
)
