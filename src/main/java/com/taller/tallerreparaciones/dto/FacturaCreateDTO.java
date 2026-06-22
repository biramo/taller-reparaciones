package com.taller.tallerreparaciones.dto;

import com.taller.tallerreparaciones.model.OrdenReparacion;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class FacturaCreateDTO {

        @NotNull(message = "El id del orden es obligatorio")
        private List<Long> ordenIds;

        @PositiveOrZero(message = "La mano de obra no puede ser negativa")
        private double manoDeObra;


}
