package com.taller.tallerreparaciones.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ClienteResponseDTO {

    private Long id;
    private String nombre;
    private String telefono;
    private String email;
}