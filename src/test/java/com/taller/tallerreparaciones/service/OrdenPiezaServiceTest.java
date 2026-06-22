package com.taller.tallerreparaciones.service;

import com.taller.tallerreparaciones.dto.OrdenPiezaCreateDTO;
import com.taller.tallerreparaciones.exception.StockInsuficienteException;
import com.taller.tallerreparaciones.model.OrdenReparacion;
import com.taller.tallerreparaciones.model.Pieza;
import com.taller.tallerreparaciones.repository.OrdenPiezaRepository;
import com.taller.tallerreparaciones.repository.OrdenReparacionRepository;
import com.taller.tallerreparaciones.repository.PiezaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrdenPiezaServiceTest {

    @Mock
    private OrdenPiezaRepository ordenPiezaRepository;

    @Mock
    private OrdenReparacionRepository ordenReparacionRepository;

    @Mock
    private PiezaRepository piezaRepository;

    @InjectMocks
    private OrdenPiezaService ordenPiezaService;

    @Test
    void noDebePermitirUsarMasStockDelDisponible() {

        OrdenReparacion orden = new OrdenReparacion();
        orden.setId(1L);

        Pieza pieza = new Pieza();
        pieza.setId(1L);
        pieza.setNombre("Pantalla");
        pieza.setStock(2);

        OrdenPiezaCreateDTO dto = new OrdenPiezaCreateDTO();
        dto.setOrdenId(1L);
        dto.setPiezaId(1L);
        dto.setCantidad(5);

        when(ordenReparacionRepository.findById(1L))
                .thenReturn(Optional.of(orden));

        when(piezaRepository.findById(1L))
                .thenReturn(Optional.of(pieza));

        assertThrows(
                StockInsuficienteException.class,
                () -> ordenPiezaService.crear(dto)
        );
    }
}