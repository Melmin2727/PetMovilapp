    package com.example.petmovilapp.data.local.entity

    import androidx.room.Entity
    import androidx.room.PrimaryKey
    @Entity(tableName = "appointments")
    data class Appointment(
        @PrimaryKey(autoGenerate = true) val id: Int = 0,
        val petId: Int,
        val serviceId: Int,
        val date: String,
        val notes: String
    )
