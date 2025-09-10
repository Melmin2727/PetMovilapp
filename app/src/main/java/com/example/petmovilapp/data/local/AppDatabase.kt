package com.example.petmovilapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.petmovilapp.data.local.dao.*
import com.example.petmovilapp.data.local.entity.*

@Database(
    entities = [Pet::class, Service::class, Appointment::class, Product::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun petDao(): PetDao
    abstract fun serviceDao(): ServiceDao
    abstract fun appointmentDao(): AppointmentDao
    abstract fun productDao(): ProductDao
}
