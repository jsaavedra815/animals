package com.pucetec.animals.controllers

import com.pucetec.animals.models.responses.AnimalResponse
import com.pucetec.animals.repositories.AnimalRepository
import com.pucetec.animals.services.AnimalService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/animals")
class AnimalController(
    val animalService: AnimalService,
) {
    @GetMapping
    fun findAll(): List<AnimalResponse> = animalService.getAll()

    @GetMapping("{id}")
    fun getAnimalById(@PathVariable id: Long): AnimalResponse =
        animalService.getAnimalById(id)

    @GetMapping("/alimentation/{alimentation}")
    fun getAnimalByAlimentation(@PathVariable alimentation: String): List<AnimalResponse> =
        animalService.getAnimalByAlimentationType(alimentation)
}