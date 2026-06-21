package com.taller.tallerreparaciones.repository;

import com.taller.tallerreparaciones.model.OrdenPieza;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OrdenPiezaRepository extends JpaRepository<OrdenPieza, Long> {
}