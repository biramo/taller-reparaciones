package com.taller.tallerreparaciones.service;

import com.taller.tallerreparaciones.dto.PiezaCreateDTO;
import com.taller.tallerreparaciones.dto.PiezaResponseDTO;
import com.taller.tallerreparaciones.exception.ResourceNotFoundException;
import com.taller.tallerreparaciones.model.Pieza;
import com.taller.tallerreparaciones.repository.PiezaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PiezaService {

    private final PiezaRepository piezaRepository;

    public PiezaResponseDTO crear(PiezaCreateDTO dto){
        Pieza pieza= new Pieza();
        pieza.setNombre(dto.getNombre());
        pieza.setPrecio(dto.getPrecio());
        pieza.setStock(dto.getStock());

        Pieza guardado= piezaRepository.save(pieza);

        return convertirAResponseDTO(guardado);
    }

    public List<PiezaResponseDTO> obtenerTodos(){
        return piezaRepository.findAll().stream()
                .map(this::convertirAResponseDTO)
                .toList();
    }

    public PiezaResponseDTO obtenerPorId(Long id){
        Pieza pieza=piezaRepository.findById(id)
                .orElseThrow(()-> exceptionNoEncontradoId(id));
        return convertirAResponseDTO(pieza);
    }

    public void eliminar(Long id){
        if(!piezaRepository.existsById(id)){
            throw exceptionNoEncontradoId(id);
        }
        piezaRepository.deleteById(id);
    }

    private PiezaResponseDTO convertirAResponseDTO(Pieza pieza) {
        return new PiezaResponseDTO(
                pieza.getId(),
                pieza.getNombre(),
                pieza.getPrecio(),
                pieza.getStock()
        );
    }

    private ResourceNotFoundException exceptionNoEncontradoId(Long id){
        return new ResourceNotFoundException("Pieza no encontrada con id: " + id);
    }

}
