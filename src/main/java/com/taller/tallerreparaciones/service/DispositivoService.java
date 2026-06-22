package com.taller.tallerreparaciones.service;

import com.taller.tallerreparaciones.dto.DispositivoCreateDTO;
import com.taller.tallerreparaciones.dto.DispositivoResponseDTO;
import com.taller.tallerreparaciones.exception.ResourceNotFoundException;
import com.taller.tallerreparaciones.model.Cliente;
import com.taller.tallerreparaciones.model.Dispositivo;
import com.taller.tallerreparaciones.repository.ClienteRepository;
import com.taller.tallerreparaciones.repository.DispositivoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DispositivoService {

    private final DispositivoRepository dispositivoRepository;
    private final ClienteRepository clienteRepository;

    public DispositivoResponseDTO crear(DispositivoCreateDTO dto) {
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cliente no encontrado con id: " + dto.getClienteId()));

        Dispositivo dispositivo = new Dispositivo();
        dispositivo.setCliente(cliente);
        dispositivo.setTipoDispositivo(dto.getTipoDispositivo());
        dispositivo.setMarca(dto.getMarca());
        dispositivo.setModelo(dto.getModelo());
        dispositivo.setNumeroSerie(dto.getNumeroSerie());

        Dispositivo guardado = dispositivoRepository.save(dispositivo);
        return convertirAResponseDTO(guardado);
    }

    public List<DispositivoResponseDTO> obtenerTodos() {
        return dispositivoRepository.findAll().stream()
                .map(this::convertirAResponseDTO)
                .toList();
    }

    public DispositivoResponseDTO obtenerPorId(Long id) {
        Dispositivo dispositivo = dispositivoRepository.findById(id)
                .orElseThrow(() -> exceptionNoEncontradoId(id));
        return convertirAResponseDTO(dispositivo);
    }

    public void eliminar(Long id) {
        if (!dispositivoRepository.existsById(id)) {
            throw exceptionNoEncontradoId(id);
        }
        dispositivoRepository.deleteById(id);
    }

    private DispositivoResponseDTO convertirAResponseDTO(Dispositivo dispositivo) {
        return new DispositivoResponseDTO(
                dispositivo.getId(),
                dispositivo.getCliente().getId(),
                dispositivo.getCliente().getNombre(),
                dispositivo.getTipoDispositivo(),
                dispositivo.getMarca(),
                dispositivo.getModelo(),
                dispositivo.getNumeroSerie()
        );
    }

    private ResourceNotFoundException exceptionNoEncontradoId(Long id){
        return new ResourceNotFoundException("Dispositivo no encontrado con id: " + id);
    }
}