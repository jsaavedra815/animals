package com.pucetec.animals.models.responses

data class AnimalResponse (
    val id: Long,
    val name: String,
    val alimentation: String,
    val species: String,
    val age: Int,
)