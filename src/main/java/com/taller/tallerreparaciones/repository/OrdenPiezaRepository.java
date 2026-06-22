package com.taller.tallerreparaciones.repository;

import com.taller.tallerreparaciones.model.OrdenPieza;
import com.taller.tallerreparaciones.model.OrdenReparacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface OrdenPiezaRepository extends JpaRepository<OrdenPieza, Long> {
    List<OrdenPieza> findByOrden(OrdenReparacion orden);
}