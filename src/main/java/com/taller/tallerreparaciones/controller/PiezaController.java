package com.taller.tallerreparaciones.controller;

import com.taller.tallerreparaciones.dto.PiezaCreateDTO;
import com.taller.tallerreparaciones.dto.PiezaResponseDTO;
import com.taller.tallerreparaciones.service.PiezaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/piezas")
@RequiredArgsConstructor
public class PiezaController {

    private final PiezaService piezaService;

    @PostMapping
    public ResponseEntity<PiezaResponseDTO> crear(@Valid @RequestBody PiezaCreateDTO dto) {
        return new ResponseEntity<>(piezaService.crear(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<PiezaResponseDTO>> obtenerTodos() {
        return ResponseEntity.ok(piezaService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PiezaResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(piezaService.obtenerPorId(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        piezaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}