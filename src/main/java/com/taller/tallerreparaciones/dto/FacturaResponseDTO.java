package com.taller.tallerreparaciones.dto;

import com.taller.tallerreparaciones.model.OrdenReparacion;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class FacturaResponseDTO {

    private Long id;
    private List<Long> ordenIds;
    private double manoObra;
    private double totalPiezas;
    private double total;
    private LocalDate fechaEmision;

}
