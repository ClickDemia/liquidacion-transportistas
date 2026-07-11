package com.bastari.liquidacion_transportistas.model;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LineaFaltanteModel {
    
    private String concepto;
    private double monto;
    private LocalDate fechaFaltante;

    public LineaFaltanteModel() {
    }

}
