package com.bastari.liquidacion_transportistas.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehiculoModel {
    
    private String tipo;
    private double comision;

    public VehiculoModel() {
    
    }

    public VehiculoModel(String tipo, double comision) {
        this.tipo = tipo;
        this.comision = comision;
    }
}
