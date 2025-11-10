package com.example.demo.web.controller



import com.example.demo.service.PaisService
import com.example.demo.web.dto.PaisRequest
import com.example.demo.web.dto.PaisResponse
import com.example.demo.web.mapper.PaisMapper
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.net.URI

@RestController
@RequestMapping("/api/paises")
class PaisController(
    private val service: PaisService
) {
    @GetMapping
    fun list(): List<PaisResponse> =
        service.list().map(PaisMapper::toResponse)

    @GetMapping("/{id}")
    fun get(@PathVariable id: Long): PaisResponse =
        PaisMapper.toResponse(service.get(id))

    @PostMapping
    fun create(@RequestBody @Valid req: PaisRequest): ResponseEntity<PaisResponse> {
        val saved = service.create(req)
        val body = PaisMapper.toResponse(saved)
        return ResponseEntity.created(URI.create("/api/paises/${saved.id}")).body(body)
    }

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody @Valid req: PaisRequest): PaisResponse =
        PaisMapper.toResponse(service.update(id, req))

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Unit> {
        service.delete(id)
        return ResponseEntity.noContent().build()
    }
}
