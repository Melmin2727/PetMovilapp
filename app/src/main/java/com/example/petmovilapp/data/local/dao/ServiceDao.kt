package com.example.petmovilapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import com.example.petmovilapp.data.local.entity.Service
import kotlinx.coroutines.flow.Flow
@Dao
interface ServiceDao {
    @Query("SELECT * FROM services")
    fun getAllServices(): Flow<List<Service>>
    @Insert suspend fun insertService(service: Service)
    @Update suspend fun updateService(service: Service)
    @Delete suspend fun deleteService(service: Service) }