package com.pucetec.animals.services

import com.pucetec.animals.exceptions.AnimalNotFoundException
import com.pucetec.animals.models.responses.AnimalResponse
import com.pucetec.animals.repositories.AnimalRepository
import org.springframework.stereotype.Service

@Service
class AnimalService(
    private val animalRepository: AnimalRepository,
) {
    fun getAll(): List<AnimalResponse> {
        val animals = animalRepository.getAll()
        if (animals.isEmpty()){
            throw AnimalNotFoundException("No animals found")
        }
        return animals
    }

    fun getAnimalById(id: Long): AnimalResponse {
        val foundAnimal = animalRepository.findById(id)
        if (foundAnimal == null){
            throw AnimalNotFoundException("No animal with id $id")
        }
        return foundAnimal
    }

    fun getAnimalByAlimentationType(alimentation: String): List<AnimalResponse> {
        val foundAnimals = animalRepository.findByAlimentationType(alimentation)
        if (foundAnimals.isEmpty()){
            throw AnimalNotFoundException("No animals with alimentation type: " +
                    "$alimentation was found")
        }
        return foundAnimals
    }
}