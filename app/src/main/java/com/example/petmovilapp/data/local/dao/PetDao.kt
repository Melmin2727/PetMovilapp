package com.example.petmovilapp.data.local.dao

import androidx.room.*
import com.example.petmovilapp.data.local.entity.Pet
import kotlinx.coroutines.flow.Flow

@Dao
interface PetDao {


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPet(pet: Pet)

    @Update
    suspend fun updatePet(pet: Pet)

    @Delete
    suspend fun deletePet(pet: Pet)

    @Query("SELECT * FROM pets ORDER BY name ASC")
    fun getAllPets(): Flow<List<Pet>>

    @Query("SELECT * FROM pets WHERE id = :id")
    suspend fun getPetById(id: Int): Pet?

}
