package com.pucetec.animals.repositories

import com.pucetec.animals.models.responses.AnimalResponse
import org.springframework.stereotype.Component

@Component
class AnimalRepository {
    fun getAll(): List<AnimalResponse> {
        return listOf(
            AnimalResponse(1, "Luna", "CARNIVORO", "Perro", 3),
            AnimalResponse(2, "Milo", "CARNIVORO", "Gato", 2),
            AnimalResponse(3, "Rocky", "OMNIVORO", "Perro", 5),
            AnimalResponse(4, "Bella", "HERBIVORO", "Conejo", 1),
            AnimalResponse(5, "Max", "CARNIVORO", "Perro", 4),
            AnimalResponse(6, "Simba", "CARNIVORO", "León", 6),
            AnimalResponse(7, "Coco", "FRUGIVORO", "Loro", 12),
            AnimalResponse(8, "Nala", "CARNIVORO", "Leona", 5),
            AnimalResponse(9, "Daisy", "HERBIVORO", "Vaca", 7),
            AnimalResponse(10, "Charlie", "HERBIVORO", "Caballo", 8),
            AnimalResponse(11, "Zazu", "OMNIVORO", "Cuervo", 3),
            AnimalResponse(12, "Toby", "CARNIVORO", "Perro", 2),
            AnimalResponse(13, "Kiara", "CARNIVORO", "Leona", 4),
            AnimalResponse(14, "Lola", "CARNIVORO", "Gata", 3),
            AnimalResponse(15, "Pepper", "HERBIVORO", "Cabra", 6),
            AnimalResponse(16, "Oscar", "OMNIVORO", "Cerdo", 2),
            AnimalResponse(17, "Buddy", "CARNIVORO", "Perro", 7),
            AnimalResponse(18, "Chloe", "CARNIVORO", "Gata", 5),
            AnimalResponse(19, "Ginger", "GRANIVORO", "Gallina", 1),
            AnimalResponse(20, "Zeus", "CARNIVORO", "Lobo", 9),
            AnimalResponse(21, "Ruby", "CARNIVORO", "Gata", 4),
            AnimalResponse(22, "Kira", "CARNIVORO", "Zorro", 2),
            AnimalResponse(23, "Maya", "HERBIVORO", "Llama", 5),
            AnimalResponse(24, "Leo", "CARNIVORO", "León", 6),
            AnimalResponse(25, "Snowy", "CARNIVORO", "Oso polar", 10),
            AnimalResponse(26, "Bambi", "HERBIVORO", "Ciervo", 1),
            AnimalResponse(27, "Bolt", "CARNIVORO", "Perro", 3),
            AnimalResponse(28, "Mochi", "CARNIVORO", "Gato", 2),
            AnimalResponse(29, "Arlo", "HERBIVORO", "Elefante", 15),
            AnimalResponse(30, "Skye", "CARNIVORO", "Perra", 4)
        )
    }

    fun findById(id: Long): AnimalResponse? {
        return getAll().find {it.id == id}
    }

    fun findByAlimentationType(alimentation: String): List<AnimalResponse> {
        return getAll().filter {it.alimentation.contains(alimentation, ignoreCase = true)}
    }

}