package com.taller.tallerreparaciones.dto;


import com.taller.tallerreparaciones.model.enums.Especialidad;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TecnicoResponseDTO {

    private Long id;
    private String nombre;

    private Especialidad especialidad;
}
