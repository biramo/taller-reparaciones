package com.taller.tallerreparaciones.controller;

import com.taller.tallerreparaciones.dto.CambioEstadoOrdenReparacionDTO;
import com.taller.tallerreparaciones.dto.OrdenReparacionCreateDTO;
import com.taller.tallerreparaciones.dto.OrdenReparacionResponseDTO;
import com.taller.tallerreparaciones.service.OrdenReparacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ordenes")
@RequiredArgsConstructor
public class OrdenReparacionController {

    private final OrdenReparacionService ordenReparacionService;

    @PostMapping
    public ResponseEntity<OrdenReparacionResponseDTO> crear(@Valid @RequestBody OrdenReparacionCreateDTO dto) {
        return new ResponseEntity<>(ordenReparacionService.crear(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<OrdenReparacionResponseDTO>> obtenerTodos() {
        return ResponseEntity.ok(ordenReparacionService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrdenReparacionResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ordenReparacionService.obtenerPorId(id));
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<OrdenReparacionResponseDTO> avanzarEstado(
            @PathVariable Long id,
            @Valid @RequestBody CambioEstadoOrdenReparacionDTO dto) {
        OrdenReparacionResponseDTO actualizada =
                ordenReparacionService.avanzarEstado(id, dto.getNuevoEstado());
        return ResponseEntity.ok(actualizada);
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        ordenReparacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}