package com.taller.tallerreparaciones.service;

import com.taller.tallerreparaciones.dto.ClienteResponseDTO;
import com.taller.tallerreparaciones.dto.PiezaCreateDTO;
import com.taller.tallerreparaciones.dto.PiezaResponseDTO;
import com.taller.tallerreparaciones.model.Cliente;
import com.taller.tallerreparaciones.model.Pieza;
import com.taller.tallerreparaciones.repository.PiezaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
    private PiezaResponseDTO convertirAResponseDTO(Pieza pieza) {
        return new PiezaResponseDTO(
                pieza.getId(),
                pieza.getNombre(),
                pieza.getPrecio(),
                pieza.getStock()
        );
    }
}
