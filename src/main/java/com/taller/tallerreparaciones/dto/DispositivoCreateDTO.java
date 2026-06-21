package com.taller.tallerreparaciones.dto;

import com.taller.tallerreparaciones.model.enums.TipoDispositivo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DispositivoCreateDTO {

    @NotNull(message = "El id del cliente es obligatorio")
    private Long clienteId;

    @NotNull(message = "El tipo de dispositivo es obligatorio")
    private TipoDispositivo tipoDispositivo;

    @NotBlank(message = "La marca es obligatoria")
    private String marca;

    @NotBlank(message = "El modelo es obligatorio")
    private String modelo;

    @NotBlank(message = "El número de serie es obligatorio")
    private String numeroSerie;
}