package com.bastari.liquidacion_transportistas.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LineaComisionModel {

    private double montoVenta;
    private VehiculoModel tipoVehiculo;

    public double calcularComision() {
        double porcentaje = tipoVehiculo.getComision();
        return (porcentaje / 100) * montoVenta;
    }
}
