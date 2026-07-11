package com.bastari.liquidacion_transportistas.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MonedaModel {
    private String codigoMoneda;
    private double cotizacion;

    public MonedaModel() {
        this.codigoMoneda = "ARS";
        this.cotizacion = 1.0;
    }

    public MonedaModel(String codigoMoneda, double cotizacion) {
        this.codigoMoneda = codigoMoneda;
        this.cotizacion = cotizacion;
    }
}
