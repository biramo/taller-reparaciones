package com.taller.tallerreparaciones.dto;

import com.taller.tallerreparaciones.model.enums.Especialidad;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TecnicoCreateDTO {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;


    private Especialidad especialidad;
}
