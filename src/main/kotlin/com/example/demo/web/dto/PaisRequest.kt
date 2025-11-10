package com.example.demo.web.dto


import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Positive
import java.time.LocalDate

data class PaisRequest(
    @field:NotBlank(message = "El nombre no puede estar vacío")
    val nombre: String,

    @field:NotBlank(message = "El código no puede estar vacío")
    val codigo: String,

    @field:NotBlank(message = "La capital no puede estar vacía")
    val capital: String,

    @field:Positive(message = "La población debe ser mayor que 0", groups = [Create::class])
    val poblacion: Long? = null,

    @field:Positive(message = "La superficie debe ser mayor que 0", groups = [Create::class])
    val superficieKm2: Int? = null,

    @field:NotBlank(message = "La moneda no puede estar vacía")
    val moneda: String,

    @field:NotBlank(message = "El idioma no puede estar vacío")
    val idioma: String,

    @field:NotBlank(message = "El continente no puede estar vacío")
    val continente: String
) {
    interface Create
    interface Update
}
