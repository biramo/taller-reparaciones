package com.taller.tallerreparaciones.service;

import com.taller.tallerreparaciones.dto.FacturaCreateDTO;
import com.taller.tallerreparaciones.dto.FacturaResponseDTO;
import com.taller.tallerreparaciones.exception.EstadoInvalidoException;
import com.taller.tallerreparaciones.exception.ResourceNotFoundException;
import com.taller.tallerreparaciones.model.Factura;
import com.taller.tallerreparaciones.model.OrdenPieza;
import com.taller.tallerreparaciones.model.OrdenReparacion;
import com.taller.tallerreparaciones.model.enums.EstadoOrdenReparacion;
import com.taller.tallerreparaciones.repository.FacturaRepository;
import com.taller.tallerreparaciones.repository.OrdenPiezaRepository;
import com.taller.tallerreparaciones.repository.OrdenReparacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FacturaService {

    private final FacturaRepository facturaRepository;
    private final OrdenReparacionRepository ordenReparacionRepository;
    private final OrdenPiezaRepository ordenPiezaRepository;

    @Transactional
    public FacturaResponseDTO crear(FacturaCreateDTO dto) {
        List<OrdenReparacion> ordenes = dto.getOrdenIds().stream()
                .map(id -> ordenReparacionRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "Orden no encontrada con id: " + id)))
                .toList();

        // Comprobar que todas las órdenes están en un estado facturable
        for (OrdenReparacion orden : ordenes) {
            EstadoOrdenReparacion estado = orden.getEstado();
            if (estado != EstadoOrdenReparacion.LISTO && estado != EstadoOrdenReparacion.ENTREGADO) {
                throw new EstadoInvalidoException(
                        "La orden " + orden.getId() + " está en estado " + estado +
                                " y no se puede facturar. Debe estar LISTO o ENTREGADO.");
            }
        }

        double totalPiezas = 0;
        for (OrdenReparacion orden : ordenes) {
            List<OrdenPieza> piezasDeLaOrden = ordenPiezaRepository.findByOrden(orden);
            for (OrdenPieza op : piezasDeLaOrden) {
                totalPiezas += op.getCantidad() * op.getPrecioUnitario();
            }
        }

        double total = dto.getManoDeObra() + totalPiezas;

        Factura factura = new Factura();
        factura.setManoObra(dto.getManoDeObra());
        factura.setTotalPiezas(totalPiezas);
        factura.setTotal(total);
        factura.setFechaEmision(LocalDate.now());

        Factura guardada = facturaRepository.save(factura);

        // Asignar la factura a cada orden (lado dueño de la relación)
        for (OrdenReparacion orden : ordenes) {
            orden.setFactura(guardada);
            ordenReparacionRepository.save(orden);
        }

        guardada.setOrdenes(ordenes);
        return convertirAResponseDTO(guardada);
    }

    public List<FacturaResponseDTO> obtenerTodos() {
        return facturaRepository.findAll().stream()
                .map(this::convertirAResponseDTO)
                .toList();
    }

    public FacturaResponseDTO obtenerPorId(Long id) {
        Factura factura = facturaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con id: " + id));
        return convertirAResponseDTO(factura);
    }

    private FacturaResponseDTO convertirAResponseDTO(Factura factura) {
        List<Long> ordenIds = factura.getOrdenes().stream()
                .map(OrdenReparacion::getId)
                .toList();

        return new FacturaResponseDTO(
                factura.getId(),
                ordenIds,
                factura.getManoObra(),
                factura.getTotalPiezas(),
                factura.getTotal(),
                factura.getFechaEmision()
        );
    }
}