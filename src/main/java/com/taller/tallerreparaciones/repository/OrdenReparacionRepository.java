package com.taller.tallerreparaciones.repository;

import com.taller.tallerreparaciones.model.OrdenReparacion;
import com.taller.tallerreparaciones.model.enums.EstadoOrdenReparacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrdenReparacionRepository extends JpaRepository<OrdenReparacion, Long> {

    List<OrdenReparacion> findByEstado(EstadoOrdenReparacion estado);
}