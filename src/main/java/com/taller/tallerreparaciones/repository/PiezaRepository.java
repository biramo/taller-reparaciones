package com.taller.tallerreparaciones.repository;

import com.taller.tallerreparaciones.model.Pieza;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PiezaRepository extends JpaRepository<Pieza, Long> {
}