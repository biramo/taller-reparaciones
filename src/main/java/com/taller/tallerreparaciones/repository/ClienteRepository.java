package com.taller.tallerreparaciones.repository;

import com.taller.tallerreparaciones.exception.ResourceNotFoundException;
import com.taller.tallerreparaciones.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}