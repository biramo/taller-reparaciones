package com.taller.tallerreparaciones.service;

import com.taller.tallerreparaciones.dto.ClienteCreateDTO;
import com.taller.tallerreparaciones.dto.ClienteResponseDTO;
import com.taller.tallerreparaciones.exception.ResourceNotFoundException;
import com.taller.tallerreparaciones.model.Cliente;
import com.taller.tallerreparaciones.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor //Crea el constructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteResponseDTO crear(ClienteCreateDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setNombre(dto.getNombre());
        cliente.setTelefono(dto.getTelefono());
        cliente.setEmail(dto.getEmail());

        Cliente guardado = clienteRepository.save(cliente);
        return convertirAResponseDTO(guardado);
    }

    public List<ClienteResponseDTO> obtenerTodos() {
        return clienteRepository.findAll().stream()//Permite iterar en una lista
                .map(this::convertirAResponseDTO) //transforma cada cliente en un ResponseDTO
                .toList();
    }

    public ClienteResponseDTO obtenerPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(()-> exceptionNoEncontradoId(id));
        return convertirAResponseDTO(cliente);
    }

    public void eliminar(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw exceptionNoEncontradoId(id);
        }
        clienteRepository.deleteById(id);
    }

    //Crear la respuesta que recibe el usuario
    private ClienteResponseDTO convertirAResponseDTO(Cliente cliente) {
        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getNombre(),
                cliente.getTelefono(),
                cliente.getEmail()
        );
    }

    private ResourceNotFoundException exceptionNoEncontradoId(Long id){
        return new ResourceNotFoundException("Cliente no encontrado con id: " + id);
    }
}