package com.taller.tallerreparaciones.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "orden_pieza")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrdenPieza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "orden_id")
    private OrdenReparacion orden;

    @ManyToOne
    @JoinColumn(name = "pieza_id")
    private Pieza pieza;

    @Positive(message = "La cantidad debe ser mayor que 0")
    private int cantidad;

    @PositiveOrZero(message = "El precio unitario no puede ser negativo")
    private double precioUnitario;
}