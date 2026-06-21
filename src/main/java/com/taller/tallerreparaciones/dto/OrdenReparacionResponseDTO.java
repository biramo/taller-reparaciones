package com.taller.tallerreparaciones.dto;

import com.taller.tallerreparaciones.model.enums.EstadoOrdenReparacion;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class OrdenReparacionResponseDTO {

    private Long id;
    private Long clienteId;
    private String nombreCliente;
    private Long dispositivoId;
    private String marcaModeloDispositivo;
    private Long tecnicoId;
    private String nombreTecnico;
    private EstadoOrdenReparacion estado;
    private String descripcionProblema;
    private LocalDate fechaEntrada;
    private LocalDate fechaEstimada;
}