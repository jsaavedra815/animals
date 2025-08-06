package com.pucetec.animals.exceptions

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    data class ErrorResponse(val error: String)

    @ExceptionHandler(AnimalNotFoundException::class)
    fun handleAnimalNotFoundException(ex: AnimalNotFoundException): ResponseEntity<ErrorResponse> {
        val error = ErrorResponse(
            error= ex.message!!
        )
        return ResponseEntity<ErrorResponse>(error, HttpStatus.NOT_FOUND)
    }
}