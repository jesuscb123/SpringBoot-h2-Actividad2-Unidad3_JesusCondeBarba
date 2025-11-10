package com.example.demo.repository



import com.example.demo.domain.Pais
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface PaisRepository : JpaRepository<Pais, Long> {
    fun findByNombreIgnoreCase(nombre: String): Optional<Pais>
    fun existsByNombreIgnoreCase(nombre: String): Boolean
}
