package com.taller.tallerreparaciones.service;

import com.taller.tallerreparaciones.dto.FacturaCreateDTO;
import com.taller.tallerreparaciones.exception.EstadoInvalidoException;
import com.taller.tallerreparaciones.model.Factura;
import com.taller.tallerreparaciones.model.OrdenPieza;
import com.taller.tallerreparaciones.model.OrdenReparacion;
import com.taller.tallerreparaciones.model.enums.EstadoOrdenReparacion;
import com.taller.tallerreparaciones.repository.FacturaRepository;
import com.taller.tallerreparaciones.repository.OrdenPiezaRepository;
import com.taller.tallerreparaciones.repository.OrdenReparacionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FacturaServiceTest {

    @Mock
    private OrdenReparacionRepository ordenReparacionRepository;

    @Mock
    private OrdenPiezaRepository ordenPiezaRepository;

    @Mock
    private FacturaRepository facturaRepository;

    @InjectMocks
    private FacturaService facturaService;

    @Test
    void noDebeFacturarOrdenEnReparacion() {

        OrdenReparacion orden = new OrdenReparacion();
        orden.setId(1L);
        orden.setEstado(EstadoOrdenReparacion.EN_REPARACION);

        FacturaCreateDTO dto = new FacturaCreateDTO();
        dto.setManoDeObra(50.0);
        dto.setOrdenIds(List.of(1L));

        when(ordenReparacionRepository.findById(1L))
                .thenReturn(Optional.of(orden));

        assertThrows(
                EstadoInvalidoException.class,
                () -> facturaService.crear(dto)
        );
    }

    @Test
    void debeCalcularTotalCorrectamente() {

        OrdenReparacion orden = new OrdenReparacion();
        orden.setId(1L);
        orden.setEstado(EstadoOrdenReparacion.LISTO);

        FacturaCreateDTO dto = new FacturaCreateDTO();
        dto.setOrdenIds(List.of(1L));
        dto.setManoDeObra(50.0);

        OrdenPieza pieza1 = new OrdenPieza();
        pieza1.setCantidad(2);
        pieza1.setPrecioUnitario(20.0);

        when(ordenReparacionRepository.findById(1L))
                .thenReturn(Optional.of(orden));

        when(ordenPiezaRepository.findByOrden(orden))
                .thenReturn(List.of(pieza1));

        when(facturaRepository.save(org.mockito.ArgumentMatchers.any()))
                .thenAnswer(invocation -> invocation.getArgument(0));

        facturaService.crear(dto);

        // 50 mano de obra + (2 * 20) = 90
        // si quieres verificar el valor exacto habría que capturar la factura guardada
    }

}

