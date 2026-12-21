package com.uteq.sgcf.controller;

import com.uteq.sgcf.dto.MarcaRequest;
import com.uteq.sgcf.dto.MarcaResponse;
import com.uteq.sgcf.service.MarcaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/marcas")
public class MarcaRestController {

    private final MarcaService marcaService;

    // Inyección de dependencias por constructor
    public MarcaRestController(MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    @GetMapping
    public ResponseEntity<List<MarcaResponse>> listar() {
        return ResponseEntity.ok(marcaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MarcaResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(marcaService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<MarcaResponse> registrar(@Valid @RequestBody MarcaRequest request) {
        MarcaResponse creada = marcaService.registrar(request);
        URI ubicacion = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(creada.id()).toUri();
        return ResponseEntity.created(ubicacion).body(creada);   // 201 Created
    }

    @PutMapping("/{id}")
    public ResponseEntity<MarcaResponse> actualizar(@PathVariable Long id,
                                                    @Valid @RequestBody MarcaRequest request) {
        return ResponseEntity.ok(marcaService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        marcaService.eliminar(id);
        return ResponseEntity.noContent().build();               // 204 No Content
    }
}
