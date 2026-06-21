package com.taller.tallerreparaciones.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrdenReparacionCreateDTO {

    @NotNull(message = "El id del cliente es obligatorio")
    private Long clienteId;

    @NotNull(message = "El id del dispositivo es obligatorio")
    private Long dispositivoId;

    @NotNull(message = "El id del técnico es obligatorio")
    private Long tecnicoId;

    @NotBlank(message = "La descripción del problema es obligatoria")
    private String descripcionProblema;
}