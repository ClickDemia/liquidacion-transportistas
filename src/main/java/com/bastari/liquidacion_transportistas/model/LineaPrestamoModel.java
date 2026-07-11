package com.bastari.liquidacion_transportistas.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LineaPrestamoModel {

    private double monto; //saldopendiente
    private int cuotaPagada;
    private String concepto;

}
