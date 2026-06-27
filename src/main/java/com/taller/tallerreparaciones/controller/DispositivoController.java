package com.taller.tallerreparaciones.controller;

import com.taller.tallerreparaciones.dto.DispositivoCreateDTO;
import com.taller.tallerreparaciones.dto.DispositivoResponseDTO;
import com.taller.tallerreparaciones.service.DispositivoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dispositivos")
@RequiredArgsConstructor
public class DispositivoController {

    private final DispositivoService dispositivoService;

    @PostMapping
    public ResponseEntity<DispositivoResponseDTO> crear(@Valid @RequestBody DispositivoCreateDTO dto) {
        return new ResponseEntity<>(dispositivoService.crear(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<DispositivoResponseDTO>> obtenerTodos() {
        return ResponseEntity.ok(dispositivoService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DispositivoResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(dispositivoService.obtenerPorId(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        dispositivoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}