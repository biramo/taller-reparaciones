package com.taller.tallerreparaciones.dto;

import com.taller.tallerreparaciones.model.enums.Especialidad;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TecnicoCreateDTO {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @Enumerated(EnumType.STRING)
    private Especialidad especialidad;
}
