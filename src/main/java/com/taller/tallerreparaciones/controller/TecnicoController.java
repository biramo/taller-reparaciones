package com.taller.tallerreparaciones.controller;

import com.taller.tallerreparaciones.dto.TecnicoCreateDTO;
import com.taller.tallerreparaciones.dto.TecnicoResponseDTO;
import com.taller.tallerreparaciones.service.TecnicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tecnicos")
@RequiredArgsConstructor
public class TecnicoController {

    private final TecnicoService tecnicoService;

    @PostMapping
    public ResponseEntity<TecnicoResponseDTO> crear(@Valid @RequestBody TecnicoCreateDTO dto) {
        return new ResponseEntity<>(tecnicoService.crear(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TecnicoResponseDTO>> obtenerTodos() {
        return ResponseEntity.ok(tecnicoService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TecnicoResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(tecnicoService.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        tecnicoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}