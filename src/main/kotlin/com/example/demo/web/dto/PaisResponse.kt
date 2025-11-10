package com.example.demo.web.dto



import java.time.LocalDate

data class PaisResponse(
    val id: Long,
    val nombre: String,
    val codigo: String,
    val capital: String,
    val poblacion: Long,
    val superficieKm2: Int?,
    val moneda: String,
    val idioma: String,
    val continente: String
)
