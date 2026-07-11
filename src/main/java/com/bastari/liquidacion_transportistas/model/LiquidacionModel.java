package com.bastari.liquidacion_transportistas.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LiquidacionModel {
    
    private TransportistaModel transportista;
    private LocalDate mesLiquidacion;
    private ArrayList <LineaComisionModel> lineasComision;
    private ArrayList <LineaPrestamoModel> lineasPrestamos;
    private ArrayList <LineaFaltanteModel> lineasFaltantes;
    private double montoBanco;
    private double montoEfectivo;

    //OTRAS LINEAS Y SUBTOTALES:
        //ADICIONAL
        //FALTANTES
        //RETENCIONES
        //FORMA PAGO LINEAS CHEQUE/TRASNFERENCIA Y EFECTIVO

    public LiquidacionModel() {
        this.lineasComision = new ArrayList<>();
        this.lineasPrestamos = new ArrayList<>();
    }

    public double subtotalVenta() {
        double totalVenta = 0;
        for (LineaComisionModel linea : lineasComision) {
            totalVenta += linea.getMontoVenta();
        }
        return totalVenta;
    }

    public double subtotalComision() {
        double totalComision = 0;
        for (LineaComisionModel linea : lineasComision) {
            totalComision += linea.calcularComision();
        }
        return totalComision;
    }

    public void registrarLineasPrestamos (){
        ArrayList<PrestamoModel> prestamos = transportista.getPrestamos();
        
        //agregar lineas de prestamos de la liquidacion
        for (PrestamoModel prestamo : prestamos) {
            LineaPrestamoModel lineaPrestamo = new LineaPrestamoModel();
            lineaPrestamo.setMonto(prestamo.calcularCuota());
            lineaPrestamo.setCuotaPagada(prestamo.getCuotaActual());
            lineaPrestamo.setConcepto(prestamo.getConcepto());
            this.lineasPrestamos.add(lineaPrestamo);
        }
    }

    public void aplicarPrestamosSeleccionados(List<PrestamoModel> prestamosSeleccionados) {
        this.lineasPrestamos = new ArrayList<>();

        if (prestamosSeleccionados == null || prestamosSeleccionados.isEmpty()) {
            return;
        }

        for (PrestamoModel prestamo : prestamosSeleccionados) {
            if (prestamo == null) {
                continue;
            }

            LineaPrestamoModel lineaPrestamo = new LineaPrestamoModel();
            lineaPrestamo.setMonto(prestamo.calcularCuota());
            lineaPrestamo.setCuotaPagada(prestamo.getCuotaActual());
            lineaPrestamo.setConcepto(prestamo.getConcepto());
            this.lineasPrestamos.add(lineaPrestamo);
        }
    }

    public double subtotalPrestamos() {
        double totalPrestamos = 0;
        for (LineaPrestamoModel linea : lineasPrestamos) {
            totalPrestamos += linea.getMonto();
        }
        return totalPrestamos;
    }

    public double subtotalFaltantes() {
        double totalFaltantes = 0;
        for (LineaFaltanteModel linea : lineasFaltantes) {
            totalFaltantes += linea.getMonto();
        }
        return totalFaltantes;
    }

    public double totalLiquidacion() {
        return subtotalComision() - subtotalPrestamos() - subtotalFaltantes();
    }

    public void registrarPagoLiquidacion(double montoBanco, double montoEfectivo) {
        if (montoBanco + montoEfectivo == totalLiquidacion()) {
            //Registrar pago de la liquidacion
            this.montoBanco = montoBanco;
            this.montoEfectivo = montoEfectivo;
             //Registrar pago de la liquidacion y actualizar prestamos
            for (PrestamoModel prestamo : transportista.getPrestamos()) {
                prestamo.registrarPagoCuota();
            }
        }else{
            throw new IllegalArgumentException("El monto total de la liquidación no coincide con la suma de los pagos");
        }
    }

}
