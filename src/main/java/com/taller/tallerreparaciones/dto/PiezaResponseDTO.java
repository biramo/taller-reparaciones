package com.taller.tallerreparaciones.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class PiezaResponseDTO {

    private Long id;
    private String nombre;
    private double precio;
    private int stock;
}
