package com.taller.tallerreparaciones.dto;

import com.taller.tallerreparaciones.model.enums.TipoDispositivo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class DispositivoResponseDTO {

    private Long id;
    private Long clienteId;
    private String nombreCliente;
    private TipoDispositivo tipoDispositivo;
    private String marca;
    private String modelo;
    private String numeroSerie;
}