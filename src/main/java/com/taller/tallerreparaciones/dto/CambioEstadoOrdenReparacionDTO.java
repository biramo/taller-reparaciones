package com.taller.tallerreparaciones.dto;

import com.taller.tallerreparaciones.model.enums.EstadoOrdenReparacion;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CambioEstadoOrdenReparacionDTO {

    @NotNull(message = "El nuevo estado es obligatorio")
    private EstadoOrdenReparacion nuevoEstado;
}