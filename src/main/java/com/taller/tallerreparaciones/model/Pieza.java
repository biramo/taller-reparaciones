package com.taller.tallerreparaciones.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="piezas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Pieza {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="No puede estar vacío el nombre")
    private String nombre;

    @Positive(message = "El precio debe ser mayor que 0")
    private double precio;

    @PositiveOrZero(message="El stock no puede ser negativo")
    private int stock;

    @OneToMany(mappedBy = "pieza")
    private List<OrdenPieza> ordenesEnQueSeUsa = new ArrayList<>();
}
