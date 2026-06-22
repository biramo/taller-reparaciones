package com.taller.tallerreparaciones.service;

import com.taller.tallerreparaciones.dto.TecnicoCreateDTO;
import com.taller.tallerreparaciones.dto.TecnicoResponseDTO;
import com.taller.tallerreparaciones.exception.ResourceNotFoundException;
import com.taller.tallerreparaciones.model.Tecnico;
import com.taller.tallerreparaciones.repository.TecnicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TecnicoService {

    private final TecnicoRepository tecnicoRepository;


    public TecnicoResponseDTO crear(TecnicoCreateDTO dto){
        Tecnico tecnico = new Tecnico();

        tecnico.setNombre(dto.getNombre());
        tecnico.setEspecialidad((dto.getEspecialidad()));

        Tecnico guardado = tecnicoRepository.save(tecnico);

        return convertirAResponseDTO(guardado);
        }

    public List<TecnicoResponseDTO> obtenerTodos(){
        return tecnicoRepository.findAll().stream()
                .map(this::convertirAResponseDTO)
                .toList();
    }

    public TecnicoResponseDTO obtenerPorId(Long id){
        Tecnico tecnico = tecnicoRepository.findById(id)
                .orElseThrow(()-> exceptionNoEncontradoId(id));
        return convertirAResponseDTO(tecnico);
    }

    public void eliminar(Long id){
        if(!tecnicoRepository.existsById(id)){
            throw exceptionNoEncontradoId(id);
        }
        tecnicoRepository.deleteById(id);
    }


    private TecnicoResponseDTO convertirAResponseDTO(Tecnico tecnico) {
        return new TecnicoResponseDTO(
                tecnico.getId(),
                tecnico.getNombre(),
                tecnico.getEspecialidad()
                );
    }

    private ResourceNotFoundException exceptionNoEncontradoId(Long id){
        return new ResourceNotFoundException("Tecnico no encontrado con id: " + id);
    }
}

