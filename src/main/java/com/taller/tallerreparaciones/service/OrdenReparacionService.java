package com.taller.tallerreparaciones.service;

import com.taller.tallerreparaciones.dto.OrdenReparacionCreateDTO;
import com.taller.tallerreparaciones.dto.OrdenReparacionResponseDTO;
import com.taller.tallerreparaciones.exception.EstadoInvalidoException;
import com.taller.tallerreparaciones.exception.ResourceNotFoundException;
import com.taller.tallerreparaciones.model.*;
import com.taller.tallerreparaciones.model.enums.EstadoOrdenReparacion;
import com.taller.tallerreparaciones.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrdenReparacionService {

    private final OrdenReparacionRepository ordenReparacionRepository;
    private final ClienteRepository clienteRepository;
    private final DispositivoRepository dispositivoRepository;
    private final TecnicoRepository tecnicoRepository;

    public OrdenReparacionResponseDTO crear(OrdenReparacionCreateDTO dto) {
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cliente no encontrado con id: " + dto.getClienteId()));

        Dispositivo dispositivo = dispositivoRepository.findById(dto.getDispositivoId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Dispositivo no encontrado con id: " + dto.getDispositivoId()));

        Tecnico tecnico = tecnicoRepository.findById(dto.getTecnicoId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Técnico no encontrado con id: " + dto.getTecnicoId()));

        OrdenReparacion orden = new OrdenReparacion();
        orden.setCliente(cliente);
        orden.setDispositivo(dispositivo);
        orden.setTecnico(tecnico);
        orden.setDescripcionProblema(dto.getDescripcionProblema());
        orden.setEstado(EstadoOrdenReparacion.RECIBIDO);
        orden.setFechaEntrada(LocalDate.now());

        OrdenReparacion guardada = ordenReparacionRepository.save(orden);
        return convertirAResponseDTO(guardada);
    }

    public List<OrdenReparacionResponseDTO> obtenerTodos() {
        return ordenReparacionRepository.findAll().stream()
                .map(this::convertirAResponseDTO)
                .toList();
    }

    public OrdenReparacionResponseDTO obtenerPorId(Long id) {
        OrdenReparacion orden = buscarOrLanzar(id);
        return convertirAResponseDTO(orden);
    }

    public OrdenReparacionResponseDTO avanzarEstado(Long id, EstadoOrdenReparacion nuevoEstado) {
        OrdenReparacion orden = buscarOrLanzar(id);
        EstadoOrdenReparacion estadoActual = orden.getEstado();

        if (nuevoEstado.ordinal() != estadoActual.ordinal() + 1) {
            throw new EstadoInvalidoException(
                    "No se puede pasar de " + estadoActual + " a " + nuevoEstado +
                            ". El siguiente estado válido es: " + siguienteEstado(estadoActual));
        }

        orden.setEstado(nuevoEstado);
        OrdenReparacion actualizada = ordenReparacionRepository.save(orden);
        return convertirAResponseDTO(actualizada);
    }

    public void eliminar(Long id) {
        if (!ordenReparacionRepository.existsById(id)) {
            throw exceptionNoEncontradoId(id);
        }
        ordenReparacionRepository.deleteById(id);
    }

    private OrdenReparacion buscarOrLanzar(Long id) {
        return ordenReparacionRepository.findById(id)
                .orElseThrow(() -> exceptionNoEncontradoId(id));
    }

    private EstadoOrdenReparacion siguienteEstado(EstadoOrdenReparacion actual) {
        EstadoOrdenReparacion[] valores = EstadoOrdenReparacion.values();
        int siguienteIndex = actual.ordinal() + 1;
        if (siguienteIndex >= valores.length) {
            return null; // ya está en el último estado (ENTREGADO)
        }
        return valores[siguienteIndex];
    }



    private OrdenReparacionResponseDTO convertirAResponseDTO(OrdenReparacion orden) {
        return new OrdenReparacionResponseDTO(
                orden.getId(),
                orden.getCliente().getId(),
                orden.getCliente().getNombre(),
                orden.getDispositivo().getId(),
                orden.getDispositivo().getMarca() + " " + orden.getDispositivo().getModelo(),
                orden.getTecnico().getId(),
                orden.getTecnico().getNombre(),
                orden.getEstado(),
                orden.getDescripcionProblema(),
                orden.getFechaEntrada(),
                orden.getFechaEstimada()
        );
    }

    private ResourceNotFoundException exceptionNoEncontradoId(Long id){
        return new ResourceNotFoundException("Orden no encontrada con id: " + id);
    }
}