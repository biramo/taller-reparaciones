package com.taller.tallerreparaciones.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "facturas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "factura")
    private List<OrdenReparacion> ordenes = new ArrayList<>();

    @PositiveOrZero(message = "La mano de obra no puede ser negativa")
    private double manoObra;

    @PositiveOrZero(message = "El total de piezas no puede ser negativo")
    private double totalPiezas;

    @PositiveOrZero(message = "El total no puede ser negativo")
    private double total;

    @NotNull(message = "La fecha de emisión no puede estar vacía")
    private LocalDate fechaEmision;
}