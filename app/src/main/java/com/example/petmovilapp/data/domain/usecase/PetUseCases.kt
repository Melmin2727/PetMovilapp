package com.example.petmovilapp.data.domain.usecase

import com.example.petmovilapp.data.local.entity.Pet
import com.example.petmovilapp.data.repo.PetRepository

class AddPetUseCase(private val repository: PetRepository) {
    suspend operator fun invoke(pet: Pet) = repository.addPet(pet)
}

class DeletePetUseCase(private val repository: PetRepository) {
    suspend operator fun invoke(pet: Pet) = repository.deletePet(pet)
}

class GetPetsUseCase(private val repository: PetRepository) {
    operator fun invoke() = repository.pets  // usar el Flow que viene del DAO
}

class UpdatePetUseCase(private val repository: PetRepository) {
    suspend operator fun invoke(pet: Pet) = repository.updatePet(pet)
}
