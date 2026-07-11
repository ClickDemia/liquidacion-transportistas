package com.bastari.liquidacion_transportistas.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LiquidacionModelTest {

    @Test
    void aplicarPrestamosSeleccionadosGeneraLineasYDescuentaElTotal() {
        TransportistaModel transportista = new TransportistaModel();
        transportista.setCuit("20-12345678-9");

        PrestamoModel prestamo = new PrestamoModel();
        prestamo.setConcepto("Anticipo de gasolina");
        prestamo.setMonto(1200.0);
        prestamo.setCantidadCuotas(6);
        prestamo.setCuotaActual(2);
        prestamo.setSaldoPendiente(800.0);
        transportista.getPrestamos().add(prestamo);

        LiquidacionModel liquidacion = new LiquidacionModel();
        liquidacion.setTransportista(transportista);

        liquidacion.aplicarPrestamosSeleccionados(List.of(prestamo));

        assertEquals(1, liquidacion.getLineasPrestamos().size());
        assertEquals(200.0, liquidacion.getLineasPrestamos().get(0).getMonto());
        assertEquals(200.0, liquidacion.subtotalPrestamos());
        assertTrue(liquidacion.getLineasPrestamos().get(0).getConcepto().contains("Anticipo"));
    }
}
