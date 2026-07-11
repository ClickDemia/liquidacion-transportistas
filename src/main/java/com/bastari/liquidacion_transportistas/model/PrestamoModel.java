package com.bastari.liquidacion_transportistas.model;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PrestamoModel {
    private TransportistaModel transportista;
    private String concepto;
    private MonedaModel moneda;
    private LocalDate fechaOtorgamiento;
    private double monto;
    private int cantidadCuotas;
    private int cuotaActual;//1, 3, 6
    private double saldoPendiente;

    public PrestamoModel() {
        this.cuotaActual = 0;
        this.saldoPendiente = monto;
    }

    public double calcularCuota() {
        if (cantidadCuotas <= 0) {
            return 0;
        }
        return monto / cantidadCuotas;
    }

    public double calcularSaldoPendiente() {
        return monto - (cuotaActual * calcularCuota());
    }

    public void registrarPagoCuota() {
        if (cuotaActual < cantidadCuotas) {
            cuotaActual++;
            saldoPendiente = calcularSaldoPendiente();
        }
    }
}
