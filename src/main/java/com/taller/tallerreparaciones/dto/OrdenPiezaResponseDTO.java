package com.taller.tallerreparaciones.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class OrdenPiezaResponseDTO {

    private Long id;
    private Long ordenId;
    private Long piezaId;
    private String nombrePieza;
    private int cantidad;
    private double precioUnitario;
    private double subtotal;
}