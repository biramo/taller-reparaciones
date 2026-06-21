package com.taller.tallerreparaciones.model;

import com.taller.tallerreparaciones.model.enums.EstadoOrdenReparacion;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orden_reparacion")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class OrdenReparacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="cliente_id")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name="dispositivo_id")
    private Dispositivo dispositivo;

    @ManyToOne
    @JoinColumn(name="tecnico_id")
    private Tecnico tecnico;

    @ManyToOne
    @JoinColumn(name = "factura_id")
    private Factura factura;

    @Enumerated(EnumType.STRING)
    private EstadoOrdenReparacion estado;

    @NotBlank(message="La descripcion de los problemas es obligatoria")
    private String descripcionProblema;

    @NotNull(message="La fecha de entra es obligatoria")
    private LocalDate fechaEntrada;

    private LocalDate fechaEstimada;

    @OneToMany(mappedBy = "orden")
    private List<OrdenPieza> piezasUsadas = new ArrayList<>();




}