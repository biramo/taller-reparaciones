package com.taller.tallerreparaciones.service;

import com.taller.tallerreparaciones.exception.EstadoInvalidoException;
import com.taller.tallerreparaciones.model.Cliente;
import com.taller.tallerreparaciones.model.Dispositivo;
import com.taller.tallerreparaciones.model.OrdenReparacion;
import com.taller.tallerreparaciones.model.Tecnico;
import com.taller.tallerreparaciones.model.enums.EstadoOrdenReparacion;
import com.taller.tallerreparaciones.repository.ClienteRepository;
import com.taller.tallerreparaciones.repository.DispositivoRepository;
import com.taller.tallerreparaciones.repository.OrdenReparacionRepository;
import com.taller.tallerreparaciones.repository.TecnicoRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrdenReparacionServiceTest {

    @Mock
    private OrdenReparacionRepository ordenReparacionRepository;

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private DispositivoRepository dispositivoRepository;

    @Mock
    private TecnicoRepository tecnicoRepository;

    @InjectMocks
    private OrdenReparacionService ordenReparacionService;

    @Test
    void noDebePermitirSaltarEstados() {

        Cliente cliente = new Cliente();
        cliente.setId(1L);
        cliente.setNombre("Juan");

        Dispositivo dispositivo = new Dispositivo();
        dispositivo.setId(1L);

        Tecnico tecnico = new Tecnico();
        tecnico.setId(1L);
        tecnico.setNombre("Pedro");

        OrdenReparacion orden = new OrdenReparacion();
        orden.setId(1L);
        orden.setCliente(cliente);
        orden.setDispositivo(dispositivo);
        orden.setTecnico(tecnico);
        orden.setEstado(EstadoOrdenReparacion.RECIBIDO);

        when(ordenReparacionRepository.findById(1L))
                .thenReturn(Optional.of(orden));

        assertThrows(
                EstadoInvalidoException.class,
                () -> ordenReparacionService.avanzarEstado(
                        1L,
                        EstadoOrdenReparacion.LISTO
                )
        );
    }
    @Test
    void debePermitirAvanzarAlSiguienteEstado() {

        Cliente cliente = new Cliente();
        cliente.setId(1L);
        cliente.setNombre("Juan");

        Dispositivo dispositivo = new Dispositivo();
        dispositivo.setId(1L);
        dispositivo.setMarca("Apple");
        dispositivo.setModelo("iPhone");

        Tecnico tecnico = new Tecnico();
        tecnico.setId(1L);
        tecnico.setNombre("Pedro");

        OrdenReparacion orden = new OrdenReparacion();
        orden.setId(1L);
        orden.setCliente(cliente);
        orden.setDispositivo(dispositivo);
        orden.setTecnico(tecnico);
        orden.setEstado(EstadoOrdenReparacion.RECIBIDO);

        when(ordenReparacionRepository.findById(1L))
                .thenReturn(Optional.of(orden));

        when(ordenReparacionRepository.save(orden))
                .thenReturn(orden);

        ordenReparacionService.avanzarEstado(
                1L,
                EstadoOrdenReparacion.DIAGNOSTICADO
        );
    }
}