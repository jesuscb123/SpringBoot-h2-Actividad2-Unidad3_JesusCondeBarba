package com.example.demo.domain


import jakarta.persistence.*
import java.time.LocalDate

@Entity
@Table(name = "pais")
data class Pais(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(name = "nombre", nullable = false, unique = true)
    val nombre: String,

    // valores aproximados
    @Column(name = "codigo_iso")
    val codigoIso: String,

    @Column(name = "capital")
    val capital: String,

    @Column(name = "poblacion")
    val poblacion: Int,        // distancia media al Sol en AU

    @Column(name = "superficie_Mk2")
    val superficieMk2: Double? = null,

    @Column(name = "moneda")
    val moneda: String,

    @Column(name = "idioma_principal")
    val idiomaPrincipal: String,

    @Column(name = "continente")
    val continente: String
)
