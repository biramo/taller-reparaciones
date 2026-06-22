package com.taller.tallerreparaciones.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrdenPiezaCreateDTO {

    @NotNull(message = "El id de la orden es obligatorio")
    private Long ordenId;

    @NotNull(message = "El id de la pieza es obligatorio")
    private Long piezaId;

    @Positive(message = "La cantidad debe ser mayor que 0")
    private int cantidad;
}