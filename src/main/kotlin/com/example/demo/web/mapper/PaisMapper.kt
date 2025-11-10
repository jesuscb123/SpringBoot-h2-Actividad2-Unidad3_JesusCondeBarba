package com.example.demo.web.mapper

import com.example.demo.domain.Pais
import com.example.demo.web.dto.PaisRequest
import com.example.demo.web.dto.PaisResponse

object PaisMapper {
    fun toEntity(req: PaisRequest): Pais = Pais(
        nombre = req.nombre.trim(),
        codigoIso = req.codigo.trim(),                // codigo -> codigoIso
        capital = req.capital.trim(),
        poblacion = (req.poblacion ?: 0L).toInt(),    // Long? -> Int
        superficieMk2 = req.superficieKm2?.toDouble(),// km2 -> Mk2? (si mantienes Mk2, divide tú)
        moneda = req.moneda.trim(),
        idiomaPrincipal = req.idioma.trim(),          // idioma -> idiomaPrincipal
        continente = req.continente.trim()
    )

    fun toResponse(p: Pais): PaisResponse = PaisResponse(
        id = p.id!!,
        nombre = p.nombre,
        codigo = p.codigoIso,
        capital = p.capital,
        poblacion = p.poblacion.toLong(),
        superficieKm2 = p.superficieMk2?.toInt(),
        moneda = p.moneda,
        idioma = p.idiomaPrincipal,
        continente = p.continente
    )

    fun merge(entity: Pais, req: PaisRequest): Pais =
        entity.copy(
            nombre = req.nombre.trim(),
            codigoIso = req.codigo.trim(),
            capital = req.capital.trim(),
            poblacion = req.poblacion?.toInt() ?: entity.poblacion,
            superficieMk2 = req.superficieKm2?.toDouble() ?: entity.superficieMk2,
            moneda = req.moneda.trim(),
            idiomaPrincipal = req.idioma.trim(),
            continente = req.continente.trim()
        )
}
