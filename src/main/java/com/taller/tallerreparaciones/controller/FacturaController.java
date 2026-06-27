package com.taller.tallerreparaciones.controller;

import com.taller.tallerreparaciones.dto.FacturaCreateDTO;
import com.taller.tallerreparaciones.dto.FacturaResponseDTO;
import com.taller.tallerreparaciones.service.FacturaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facturas")
@RequiredArgsConstructor
public class FacturaController {

    private final FacturaService facturaService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<FacturaResponseDTO> añadir(@Valid @RequestBody FacturaCreateDTO dto){
        return new ResponseEntity<>(facturaService.crear(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<FacturaResponseDTO>> obtenerTodos(){

        return ResponseEntity.ok(facturaService.obtenerTodos());

    }

    @GetMapping("/{id}")
    public ResponseEntity<FacturaResponseDTO> obtenerPorId(@PathVariable Long id){
        return ResponseEntity.ok(facturaService.obtenerPorId(id));
    }

}
