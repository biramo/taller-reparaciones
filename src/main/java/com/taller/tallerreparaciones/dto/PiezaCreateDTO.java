package com.taller.tallerreparaciones.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PiezaCreateDTO {

    @NotBlank(message="No puede estar vacío el nombre")
    private String nombre;

    @Positive(message = "El precio debe ser mayor que 0")
    private double precio;

    @PositiveOrZero(message="El stock no puede ser negativo")
    private int stock;

}
