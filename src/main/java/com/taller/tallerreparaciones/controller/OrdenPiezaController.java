package com.taller.tallerreparaciones.controller;

import com.taller.tallerreparaciones.dto.OrdenPiezaCreateDTO;
import com.taller.tallerreparaciones.dto.OrdenPiezaResponseDTO;
import com.taller.tallerreparaciones.service.OrdenPiezaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orden-piezas")
@RequiredArgsConstructor
public class OrdenPiezaController {

    private final OrdenPiezaService ordenPiezaService;

    @PostMapping
    public ResponseEntity<OrdenPiezaResponseDTO>añadir(@Valid @RequestBody OrdenPiezaCreateDTO dto){

        return new ResponseEntity<>(ordenPiezaService.crear(dto) , HttpStatus.CREATED);
    }

    @GetMapping("/orden/{ordenId}")
    public ResponseEntity<List<OrdenPiezaResponseDTO>>obtenerPorOrden(@PathVariable Long ordenId){
        return ResponseEntity.ok(ordenPiezaService.obtenerPorOrden(ordenId));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        ordenPiezaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
