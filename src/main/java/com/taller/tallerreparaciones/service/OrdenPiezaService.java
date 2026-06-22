package com.taller.tallerreparaciones.service;

import com.taller.tallerreparaciones.dto.OrdenPiezaCreateDTO;
import com.taller.tallerreparaciones.dto.OrdenPiezaResponseDTO;
import com.taller.tallerreparaciones.exception.ResourceNotFoundException;
import com.taller.tallerreparaciones.exception.StockInsuficienteException;
import com.taller.tallerreparaciones.model.OrdenPieza;
import com.taller.tallerreparaciones.model.OrdenReparacion;
import com.taller.tallerreparaciones.model.Pieza;
import com.taller.tallerreparaciones.repository.OrdenPiezaRepository;
import com.taller.tallerreparaciones.repository.OrdenReparacionRepository;
import com.taller.tallerreparaciones.repository.PiezaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrdenPiezaService {

    private final OrdenPiezaRepository ordenPiezaRepository;
    private final OrdenReparacionRepository ordenReparacionRepository;
    private final PiezaRepository piezaRepository;

    @Transactional
    public OrdenPiezaResponseDTO crear(OrdenPiezaCreateDTO dto) {
        OrdenReparacion orden = ordenReparacionRepository.findById(dto.getOrdenId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Orden no encontrada con id: " + dto.getOrdenId()));

        Pieza pieza = piezaRepository.findById(dto.getPiezaId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Pieza no encontrada con id: " + dto.getPiezaId()));

        if (pieza.getStock() < dto.getCantidad()) {
            throw new StockInsuficienteException(
                    "Stock insuficiente para '" + pieza.getNombre() + "'. Disponible: "
                            + pieza.getStock() + ", solicitado: " + dto.getCantidad());
        }

        pieza.setStock(pieza.getStock() - dto.getCantidad());
        piezaRepository.save(pieza);

        OrdenPieza ordenPieza = new OrdenPieza();
        ordenPieza.setOrden(orden);
        ordenPieza.setPieza(pieza);
        ordenPieza.setCantidad(dto.getCantidad());
        ordenPieza.setPrecioUnitario(pieza.getPrecio());

        OrdenPieza guardada = ordenPiezaRepository.save(ordenPieza);
        return convertirAResponseDTO(guardada);
    }
    /*METODO NO USADO*/
    public List<OrdenPiezaResponseDTO> obtenerTodos(){
        return ordenPiezaRepository.findAll().stream()
                .map(this::convertirAResponseDTO).toList();
    }


    public List<OrdenPiezaResponseDTO> obtenerPorOrden(Long ordenId) {
        OrdenReparacion orden = ordenReparacionRepository.findById(ordenId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Orden no encontrada con id: " + ordenId));

        return ordenPiezaRepository.findByOrden(orden).stream()
                .map(this::convertirAResponseDTO)
                .toList();
    }

    @Transactional
    public void eliminar(Long id) {
        OrdenPieza ordenPieza = ordenPiezaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Registro de pieza en orden no encontrado con id: " + id));

        // Al quitar la pieza de la orden, se devuelve el stock
        Pieza pieza = ordenPieza.getPieza();
        pieza.setStock(pieza.getStock() + ordenPieza.getCantidad());
        piezaRepository.save(pieza);

        ordenPiezaRepository.deleteById(id);
    }

    private OrdenPiezaResponseDTO convertirAResponseDTO(OrdenPieza ordenPieza) {
        double subtotal = ordenPieza.getPieza().getPrecio() * ordenPieza.getCantidad();
        return new OrdenPiezaResponseDTO(
                ordenPieza.getId(),
                ordenPieza.getOrden().getId(),
                ordenPieza.getPieza().getId(),
                ordenPieza.getPieza().getNombre(),
                ordenPieza.getCantidad(),
                ordenPieza.getPrecioUnitario(),
                subtotal
        );
    }
}