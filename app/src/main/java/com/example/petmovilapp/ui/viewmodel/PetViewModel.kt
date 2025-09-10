package com.example.petmovilapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.petmovilapp.data.local.entity.Pet
import com.example.petmovilapp.data.domain.usecase.AddPetUseCase
import com.example.petmovilapp.data.domain.usecase.DeletePetUseCase
import com.example.petmovilapp.data.domain.usecase.GetPetsUseCase
import com.example.petmovilapp.data.domain.usecase.UpdatePetUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PetViewModel(
    private val getPetsUseCase: GetPetsUseCase,
    private val addPetUseCase: AddPetUseCase,
    private val updatePetUseCase: UpdatePetUseCase,
    private val deletePetUseCase: DeletePetUseCase
) : ViewModel() {

    private val _pets = MutableStateFlow<List<Pet>>(emptyList())
    val pets: StateFlow<List<Pet>> = _pets

    init {
        loadPets()
    }

    private fun loadPets() {
        viewModelScope.launch {
            getPetsUseCase().collect { list ->
                _pets.value = list
            }
        }
    }

    fun addPet(pet: Pet) {
        viewModelScope.launch {
            addPetUseCase(pet)
            loadPets() // recarga la lista
        }
    }

    fun updatePet(pet: Pet) {
        viewModelScope.launch {
            updatePetUseCase(pet)
            loadPets()
        }
    }

    fun deletePet(pet: Pet) {
        viewModelScope.launch {
            deletePetUseCase(pet)
            loadPets()
        }
    }
}
