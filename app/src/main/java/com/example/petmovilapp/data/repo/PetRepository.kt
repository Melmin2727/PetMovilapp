package com.example.petmovilapp.data.repo

import com.example.petmovilapp.data.domain.model.PetModel
import com.example.petmovilapp.data.local.dao.PetDao
import com.example.petmovilapp.data.local.entity.Pet
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PetRepository(private val dao: PetDao) {

    val pets: Flow<List<Pet>> = dao.getAllPets()

    suspend fun addPet(pet: Pet) {
        dao.insertPet(pet)
    }

    suspend fun updatePet(pet: Pet) {
        dao.updatePet(pet)
    }

    suspend fun deletePet(pet: Pet) {
        dao.deletePet(pet)
    }
}
