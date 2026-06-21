package com.taller.tallerreparaciones.repository;

import com.taller.tallerreparaciones.model.Factura;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacturaRepository extends JpaRepository<Factura, Long> {
}